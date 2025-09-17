package com.microservices.order_service.dto;


import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PurchaseRequest {
    @NotNull(message = "Product is not mandatory")
    private String productId;

    @Positive(message = "Quantity must be greater than 0")
    private int quantity;
}
