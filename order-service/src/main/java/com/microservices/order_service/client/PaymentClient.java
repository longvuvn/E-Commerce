package com.microservices.order_service.client;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.UUID;

@FeignClient(
        name= "product-service",
        url = "${application.config.payment-uri}"
)
public interface PaymentClient {

    @PostMapping
    UUID requestOrderPayment(@RequestBody PaymentRequest request);
}
