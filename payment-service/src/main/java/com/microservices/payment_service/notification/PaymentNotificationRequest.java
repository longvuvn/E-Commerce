package com.microservices.payment_service.notification;

import com.microservices.payment_service.dto.CustomerDto;
import com.microservices.payment_service.enums.PaymentMethod;
import com.microservices.payment_service.enums.PaymentStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.UUID;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaymentNotificationRequest {
    private String orderReference;
    private BigDecimal amount;
    private PaymentStatus paymentStatus;
    private PaymentMethod paymentMethod;
    private String fullName;
    private String email;
}
