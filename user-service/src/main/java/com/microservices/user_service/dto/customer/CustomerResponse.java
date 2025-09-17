package com.microservices.user_service.dto.customer;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomerResponse {
    private String id;
    private String fullName;
    private String email;
    private String password;
    private String roleName;
    private String status;
    private String phoneNumber;
    private String createdAt;
    private String updatedAt;
}
