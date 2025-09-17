package com.microservices.order_service.services;

import com.microservices.order_service.dto.OrderDetailRequest;
import com.microservices.order_service.dto.OrderDetailResponse;

import java.util.List;

public interface OrderDetailService {
    void saveOrderDetail(OrderDetailRequest orderDetailRequest);
    List<OrderDetailResponse> findAllOrderId(String id);
}
