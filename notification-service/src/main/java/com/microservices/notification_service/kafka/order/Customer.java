package com.microservices.notification_service.kafka.order;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.nio.charset.StandardCharsets;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Customer {
    private String id;
    private String fullName;
    private String email;
    private String phoneNumber;


    public String getFullName() {
        return new String(fullName.getBytes(StandardCharsets.UTF_8), StandardCharsets.UTF_8);
    }

    public void setFullName(String fullName) {
        this.fullName = new String(fullName.getBytes(StandardCharsets.UTF_8), StandardCharsets.UTF_8);
    }
}
