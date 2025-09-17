package com.microservices.order_service.services.Impl;

import com.microservices.order_service.client.CustomerClient;
import com.microservices.order_service.client.PaymentClient;
import com.microservices.order_service.client.PaymentRequest;
import com.microservices.order_service.client.ProductClient;
import com.microservices.order_service.dto.OrderDetailRequest;
import com.microservices.order_service.dto.OrderRequest;
import com.microservices.order_service.dto.OrderResponse;
import com.microservices.order_service.dto.PurchaseRequest;
import com.microservices.order_service.exception.BusinessException;
import com.microservices.order_service.kafka.OrderConfirmation;
import com.microservices.order_service.kafka.OrderProduce;
import com.microservices.order_service.models.Order;
import com.microservices.order_service.repositories.OrderRepository;
import com.microservices.order_service.services.OrderDetailService;
import com.microservices.order_service.services.OrderService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final CustomerClient customerClient;
    private final ProductClient productClient;
    private final ModelMapper modelMapper;
    private final OrderDetailService orderDetailService;
    private final OrderProduce orderProduce;
    private final PaymentClient paymentClient;


    @Override
    public List<OrderResponse> getAllOrders() {
        List<Order> orders = orderRepository.findAll();
        return orders.stream()
                .map(order -> modelMapper.map(order, OrderResponse.class))
                .collect(Collectors.toList());
    }

    @Override
    public OrderResponse getOrderById(String id) {
        UUID orderId = UUID.fromString(id);
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new BusinessException("Order not found"));
        return modelMapper.map(order, OrderResponse.class);
    }


    @Override
    public UUID createOrder(OrderRequest orderRequest) {
        // check customer
        var customer = customerClient.getById(orderRequest.getCustomerId())
                .orElseThrow(() -> new BusinessException("Can not create order: No customer exists with the provided ID"));

        // purchase products
        var purchaseProducts = productClient.purchaseProduct(orderRequest.getProducts());



        // map orderRequest -> Order entity
        var order = modelMapper.map(orderRequest, Order.class);
        order = orderRepository.save(order);

        for (PurchaseRequest purchaseRequest : orderRequest.getProducts()) {
            orderDetailService.saveOrderDetail(
                    new OrderDetailRequest(
                            null,
                            order.getId().toString(),
                            purchaseRequest.getProductId(),
                            purchaseRequest.getQuantity()
                    )
            );
        }

        // start process payment
        var paymentRequest = new PaymentRequest(
                orderRequest.getAmount(),
                orderRequest.getPaymentMethod(),
                order.getId().toString(),
                orderRequest.getReference(),
                customer
        );
        paymentClient.requestOrderPayment(paymentRequest);

        // send order confirmation
        orderProduce.sendOrderConfirmation(
                new OrderConfirmation(
                        orderRequest.getReference(),
                        orderRequest.getAmount(),
                        orderRequest.getPaymentMethod(),
                        customer,
                        purchaseProducts
                )
        );

        return order.getId();
    }

}
