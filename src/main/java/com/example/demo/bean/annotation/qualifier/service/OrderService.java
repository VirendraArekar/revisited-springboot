package com.example.demo.bean.annotation.qualifier.service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service("qualifierOrderService")
public class OrderService {

    private final PaymentService paymentService;

    public OrderService(
            @Qualifier("razorpayService")
            PaymentService paymentService) {
        this.paymentService = paymentService;
    }
}
