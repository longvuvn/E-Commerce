package com.microservices.payment_service.dto;


import com.microservices.payment_service.enums.PaymentMethod;
import com.microservices.payment_service.enums.PaymentStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;



@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaymentRequest {
    private String id;
    private BigDecimal amount;
    private PaymentMethod paymentMethod;
    private PaymentStatus paymentStatus;
    private String orderId;
    private String orderReference;
    private CustomerDto customer;
}
