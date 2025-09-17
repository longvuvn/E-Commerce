package com.microservices.order_service.services.Impl;

import com.microservices.order_service.dto.OrderDetailRequest;
import com.microservices.order_service.dto.OrderDetailResponse;
import com.microservices.order_service.models.OrderDetail;
import com.microservices.order_service.repositories.OrderDetailRepository;
import com.microservices.order_service.services.OrderDetailService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
public class OrderDetailServiceImpl implements OrderDetailService {

    private final OrderDetailRepository orderDetailRepository;
    private final ModelMapper modelMapper;

    @Override
    public void saveOrderDetail(OrderDetailRequest orderDetailRequest) {
        var orderdetail = modelMapper.map(orderDetailRequest, OrderDetail.class);
        orderDetailRepository.save(orderdetail);
    }

    @Override
    public List<OrderDetailResponse> findAllOrderId(String id) {
        UUID orderId = UUID.fromString(id);
        List<OrderDetail> orderDetails = orderDetailRepository.findAllByOrderId(orderId);
        return orderDetails.stream()
                .map(orderDetail -> modelMapper.map(orderDetail, OrderDetailResponse.class))
                .collect(Collectors.toList());
    }
}
