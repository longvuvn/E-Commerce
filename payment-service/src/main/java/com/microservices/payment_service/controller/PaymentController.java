package com.microservices.payment_service.controller;


import com.microservices.payment_service.dto.PaymentRequest;
import com.microservices.payment_service.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/payments")
@RequiredArgsConstructor
public class PaymentController {

    @Value("${app.message}")
    private String message;

    private final PaymentService paymentService;

    @PostMapping
    public ResponseEntity<UUID> create(@Valid @RequestBody PaymentRequest request){
        return ResponseEntity.ok(paymentService.createPayment(request));
    }

    @GetMapping("/test")
    public String getMessage() {
        return message;
    }
}
