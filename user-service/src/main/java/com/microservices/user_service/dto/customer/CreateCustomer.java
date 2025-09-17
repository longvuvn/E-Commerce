package com.microservices.user_service.dto.customer;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateCustomer {
    private String fullName;
    private String email;
    private String password;
    private String roleId;
    private String status;
    private String phoneNumber;
    private String createdAt;
    private String updatedAt;
}
