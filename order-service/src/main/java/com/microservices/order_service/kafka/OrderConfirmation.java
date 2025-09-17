package com.microservices.order_service.kafka;

import com.microservices.order_service.client.CustomerResponse;
import com.microservices.order_service.dto.PurchaseResponse;
import com.microservices.order_service.enums.PaymentMethod;

import java.math.BigDecimal;
import java.util.List;

public record OrderConfirmation(
        String orderReference,
        BigDecimal totalAmount,
        String paymentMethod,
        CustomerResponse customer,
        List<PurchaseResponse> products
) {
}
