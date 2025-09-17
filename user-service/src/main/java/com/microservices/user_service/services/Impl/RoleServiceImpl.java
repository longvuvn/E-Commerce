package com.microservices.user_service.services.Impl;


import com.microservices.user_service.dto.role.CreateRole;
import com.microservices.user_service.dto.role.RoleResponse;
import com.microservices.user_service.dto.role.UpdateRole;
import com.microservices.user_service.enums.RoleStatus;
import com.microservices.user_service.handler.exception.RoleNotFoundException;
import com.microservices.user_service.model.Role;
import com.microservices.user_service.repositories.RoleRepository;
import com.microservices.user_service.services.RoleService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;
    private final ModelMapper modelMapper;


    @Override
    public List<RoleResponse> getAllRoles() {
        List<Role> roles = roleRepository.findAll();
        return roles.stream()
                .map(role -> modelMapper.map(role, RoleResponse.class))
                .collect(Collectors.toList());
    }

    @Override
    public RoleResponse getRoleById(String id) {
        UUID roleId = UUID.fromString(id);
        Role role = roleRepository.findById(roleId)
                .orElseThrow(() -> new RuntimeException("Role not found"));
        return modelMapper.map(role, RoleResponse.class);
    }

    @Override
    public RoleResponse createRole(CreateRole create) {
        Role role = modelMapper.map(create, Role.class);
        role.setStatus(RoleStatus.ACTIVE);
        role = roleRepository.save(role);
        return modelMapper.map(role, RoleResponse.class);
    }

    @Override
    public RoleResponse updateRole(String id, UpdateRole update) {
        UUID roleId = UUID.fromString(id);
        Role role = roleRepository.findById(roleId)
                .orElseThrow(() -> new RoleNotFoundException("Role not found"));
        role.setName(update.getName());
        role.setStatus(RoleStatus.valueOf(update.getStatus()));
        role = roleRepository.save(role);
        return modelMapper.map(role, RoleResponse.class);
    }

    @Override
    public void deleteRole(String id) {
        UUID roleId = UUID.fromString(id);
        Role role = roleRepository.findById(roleId)
                .orElseThrow(() -> new RoleNotFoundException("Role not found"));
        if(role.getStatus() == RoleStatus.ACTIVE){
            throw new RuntimeException("Role is active");
        }
        roleRepository.delete(role);
    }
}
