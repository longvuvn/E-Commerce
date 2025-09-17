package com.microservices.user_service.services;

import com.microservices.user_service.dto.auth.AuthRefreshTokenRequest;
import com.microservices.user_service.dto.auth.AuthRequest;
import com.microservices.user_service.dto.auth.AuthResponse;
import com.microservices.user_service.dto.customer.CreateCustomer;
import com.microservices.user_service.dto.customer.CustomerResponse;
import com.microservices.user_service.dto.customer.DeleteCustomer;
import com.microservices.user_service.dto.customer.UpdateCustomer;

import java.util.List;

public interface CustomerService {
    List<CustomerResponse> getAllCustomers();
    CustomerResponse getCustomerById(String id);
    CustomerResponse createCustomer(CreateCustomer create);
    CustomerResponse updateCustomer(String id, UpdateCustomer update);
    void deleteCustomer(DeleteCustomer delete);
    AuthResponse login(AuthRequest authRequest);
    AuthResponse refreshToken(AuthRefreshTokenRequest authRefreshTokenRequest);
}
