package com.microservices.notification_service.kafka.order;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Product {
    private UUID productId;
    private String name;
    private int quantity;
    private BigDecimal price;
}
