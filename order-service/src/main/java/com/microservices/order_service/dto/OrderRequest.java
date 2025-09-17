package com.microservices.order_service.dto;



import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderRequest {
    private UUID id;
    private String reference;

    @NotBlank(message = "Customer should be present")
    private String customerId;


    @NotNull(message = "Payment method should be precised")
    private String paymentMethod;

    @Positive(message = "Order amount should be positive")
    private BigDecimal amount;

    @NotEmpty(message = "You should at least purchase one product")
    private List<PurchaseRequest> products;
}
