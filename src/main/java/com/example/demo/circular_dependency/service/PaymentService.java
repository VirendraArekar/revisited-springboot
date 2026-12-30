package com.example.demo.circular_dependency.service;

import org.springframework.stereotype.Service;

@Service("circularPaymentService")
public class PaymentService {

    private final OrderService orderService;

    public PaymentService(OrderService orderService) {
        this.orderService = orderService;
    }

    public void processPayment(Long orderId) {
        System.out.println("PaymentService: Processing payment");

        // Notify OrderService after payment
        orderService.updateOrderStatus(orderId);

        System.out.println("Payment successful");
    }
}
