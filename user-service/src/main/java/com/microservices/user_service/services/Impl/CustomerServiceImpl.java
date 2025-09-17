package com.microservices.user_service.services.Impl;


import com.microservices.user_service.config.CustomUserDetailsService;
import com.microservices.user_service.dto.auth.AuthRefreshTokenRequest;
import com.microservices.user_service.dto.auth.AuthRequest;
import com.microservices.user_service.dto.auth.AuthResponse;
import com.microservices.user_service.dto.customer.CreateCustomer;
import com.microservices.user_service.dto.customer.CustomerResponse;
import com.microservices.user_service.dto.customer.DeleteCustomer;
import com.microservices.user_service.dto.customer.UpdateCustomer;
import com.microservices.user_service.enums.UserStatus;
import com.microservices.user_service.model.Customer;
import com.microservices.user_service.model.Role;
import com.microservices.user_service.model.User;
import com.microservices.user_service.repositories.CustomerRepository;
import com.microservices.user_service.repositories.RoleRepository;
import com.microservices.user_service.services.CustomerService;
import com.microservices.user_service.util.JWTUtil;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;
    private final AuthenticationManager authenticationManager;
    private final JWTUtil jwtUtil;
    private final CustomUserDetailsService customUserDetailsService;
    private final ModelMapper modelMapper;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;



    @Override
    public List<CustomerResponse> getAllCustomers() {
        List<Customer> customers = customerRepository.findAll();
        return customers.stream()
                .map(customer -> modelMapper.map(customer, CustomerResponse.class))
                .collect(Collectors.toList());
    }

    @Override
    public CustomerResponse getCustomerById(String id) {
        UUID customerId = UUID.fromString(id);
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        return modelMapper.map(customer, CustomerResponse.class);
    }

    @Override
    public CustomerResponse createCustomer(CreateCustomer create) {
        UUID roleId = UUID.fromString(create.getRoleId());
        Role role = roleRepository.findById(roleId)
                .orElseThrow(() -> new RuntimeException("Role not found"));
        Customer customer = modelMapper.map(create, Customer.class);
        customer.setId(null);
        customer.setPassword(passwordEncoder.encode(create.getPassword()));
        customer.setRole(role);
        customer.setStatus(UserStatus.ACTIVE);
        customer = customerRepository.save(customer);
        return modelMapper.map(customer, CustomerResponse.class);
    }

    @Override
    public CustomerResponse updateCustomer(String id, UpdateCustomer update) {
        UUID customerId = UUID.fromString(id);
        UUID roleId = UUID.fromString(update.getRoleId());
        Role role = roleRepository.findById(roleId)
                .orElseThrow(() -> new RuntimeException("Role not found"));
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        customer.setFullName(update.getFullName());
        customer.setEmail(update.getEmail());
        customer.setPhoneNumber(update.getPhoneNumber());
        customer.setStatus(UserStatus.valueOf(update.getStatus()));
        customer.setRole(role);
        customer.setUpdatedAt(Instant.now());
        customer = customerRepository.save(customer);
        return modelMapper.map(customer, CustomerResponse.class);
    }

    @Override
    public void deleteCustomer(DeleteCustomer delete) {
        UUID customerId = UUID.fromString(delete.getId());
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        if(customer.getStatus() == UserStatus.ACTIVE){
            throw new RuntimeException("Customer is active");
        }
        customerRepository.delete(customer);
    }

    @Override
    public AuthResponse login(AuthRequest authRequest) {
        try{
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            authRequest.getEmail(),
                            authRequest.getPassword()
                    )
            );
        }catch(Exception e){
            throw new RuntimeException("Invalid username or password");
        }
        User user = customUserDetailsService.getUserByUsername(authRequest.getEmail());
        String accessToken = jwtUtil.generateAccessToken(user.getEmail());
        String refreshToken = jwtUtil.generateRefreshToken(user.getEmail());
        return new AuthResponse(accessToken, refreshToken);
    }

    @Override
    public AuthResponse refreshToken(AuthRefreshTokenRequest authRefreshTokenRequest) {
        String refreshToken = authRefreshTokenRequest.getRefreshToken();
        if(!jwtUtil.validateToken(refreshToken)){
            throw new RuntimeException("Invalid refresh token");
        }
        String email = jwtUtil.extractUsername(refreshToken);
        User user = customUserDetailsService.getUserByUsername(email);
        String accessToken = jwtUtil.generateAccessToken(user.getEmail());
        return new AuthResponse(accessToken, refreshToken);
    }
}
