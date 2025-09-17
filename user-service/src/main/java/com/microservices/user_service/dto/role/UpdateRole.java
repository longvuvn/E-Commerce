package com.microservices.user_service.dto.role;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdateRole {
    private String id;
    private String name;
    private String status;
}
