package com.microservices.order_service.models;


import com.microservices.order_service.enums.PaymentMethod;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import static jakarta.persistence.EnumType.STRING;

@Entity
@Table(name = "\"orders\"")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Order extends Auditing{
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private BigDecimal amount;

    private String customerId;

    @Enumerated(STRING)
    private PaymentMethod payment;

    @OneToMany(mappedBy = "order", fetch = FetchType.LAZY)
    private List<OrderDetail> orderDetails;
}
