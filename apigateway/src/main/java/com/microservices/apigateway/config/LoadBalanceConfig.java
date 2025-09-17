package com.microservices.apigateway.config;


import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.cloud.loadbalancer.annotation.LoadBalancerClient;
import org.springframework.cloud.loadbalancer.annotation.LoadBalancerClients;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;


@Configuration
@LoadBalancerClients({
        @LoadBalancerClient(name = "product-service", configuration = ProductServiceLBConfig.class),
        @LoadBalancerClient(name = "user-service", configuration = UserServiceLBConfig.class),
        @LoadBalancerClient(name = "order-service", configuration = OrderServiceLBConfig.class),
        @LoadBalancerClient(name = "payment-service", configuration = PaymentServiceLBConfig.class)
})
public class LoadBalanceConfig {
    @Bean
    @LoadBalanced
    public WebClient.Builder webClientBuilder() {
        return WebClient.builder();
    }
}   