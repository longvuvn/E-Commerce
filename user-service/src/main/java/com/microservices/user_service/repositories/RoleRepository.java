package com.microservices.user_service.repositories;

import com.microservices.user_service.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface RoleRepository extends JpaRepository <Role, UUID>{
}
