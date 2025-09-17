package com.microservices.product_service.dto.product;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductPurchaseResponse {
    private String productId;
    private String name;
    private Integer quantity;
    private String description;
    private BigDecimal price;
}
