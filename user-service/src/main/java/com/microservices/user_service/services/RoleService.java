package com.microservices.user_service.services;

import com.microservices.user_service.dto.role.CreateRole;
import com.microservices.user_service.dto.role.RoleResponse;
import com.microservices.user_service.dto.role.UpdateRole;

import java.util.List;

public interface RoleService {
    List<RoleResponse> getAllRoles();
    RoleResponse getRoleById(String id);
    RoleResponse createRole(CreateRole create);
    RoleResponse updateRole(String id, UpdateRole update);
    void deleteRole(String id);
}
