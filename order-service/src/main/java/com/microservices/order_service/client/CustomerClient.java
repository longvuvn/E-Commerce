package com.microservices.order_service.client;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Optional;

@FeignClient(
        name = "user-service",
        url = "${application.config.customer-uri}"
)
public interface CustomerClient {
    @GetMapping("/{id}")
    Optional<CustomerResponse> getById(@PathVariable("id") String id);
}
