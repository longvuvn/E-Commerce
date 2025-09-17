package com.microservices.order_service.services;

import com.microservices.order_service.dto.OrderRequest;
import com.microservices.order_service.dto.OrderResponse;

import java.util.List;
import java.util.UUID;

public interface OrderService {
    List<OrderResponse> getAllOrders();
    UUID createOrder(OrderRequest orderRequest);
    OrderResponse getOrderById(String id);
}
