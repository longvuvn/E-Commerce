package com.microservices.product_service.dto.product;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductResponse {
    private String id;
    private String name;
    private String description;
    private String price;
    private String categoryName;
    private String status;
    private Integer quantity;
    private String createdAt;
    private String updatedAt;
}
