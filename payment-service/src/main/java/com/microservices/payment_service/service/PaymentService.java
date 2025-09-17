package com.microservices.payment_service.service;

import com.microservices.payment_service.dto.PaymentRequest;
import org.springframework.cloud.openfeign.FeignClient;

import java.util.UUID;


public interface PaymentService {
    UUID createPayment(PaymentRequest request);
}
