package com.microservices.apigateway.config;


import org.springframework.beans.factory.ObjectProvider;
import org.springframework.cloud.loadbalancer.core.ReactorServiceInstanceLoadBalancer;
import org.springframework.cloud.loadbalancer.core.RoundRobinLoadBalancer;
import org.springframework.cloud.loadbalancer.core.ServiceInstanceListSupplier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ProductServiceLBConfig {

    @Bean
    ReactorServiceInstanceLoadBalancer productServiceLoadBalancer(ObjectProvider<ServiceInstanceListSupplier> supplier) {
        return new RoundRobinLoadBalancer(supplier, "product-service");
    }
}
