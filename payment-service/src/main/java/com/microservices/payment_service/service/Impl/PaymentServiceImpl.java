package com.microservices.payment_service.service.Impl;


import com.microservices.payment_service.dto.CustomerDto;
import com.microservices.payment_service.dto.PaymentRequest;
import com.microservices.payment_service.enums.PaymentStatus;
import com.microservices.payment_service.model.Payment;
import com.microservices.payment_service.notification.NotificationProducer;
import com.microservices.payment_service.notification.PaymentNotificationRequest;
import com.microservices.payment_service.repository.PaymentRepository;
import com.microservices.payment_service.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final ModelMapper modelMapper;
    private final NotificationProducer notificationProducer;

    @Override
    public UUID createPayment(PaymentRequest request) {
        Payment payment = modelMapper.map(request, Payment.class);
        payment.setStatus(PaymentStatus.PENDING);
        payment = paymentRepository.save(payment);

        notificationProducer.sendNotification(
                new PaymentNotificationRequest(
                        request.getOrderReference(),
                        request.getAmount(),
                        payment.getStatus(),
                        request.getPaymentMethod(),
                        request.getCustomer().getFullName(),
                        request.getCustomer().getEmail()
                )
        );
        return payment.getId();
    }
}
