package com.example.demo.aop.service;

import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    public String processPayment(Long orderId, double amount) {

        System.out.println("Executing PaymentService");

        System.out.println(
            "Processing payment for order: " + orderId
        );

        if (amount <= 0) {
            throw new IllegalArgumentException(
                "Payment amount must be greater than zero"
            );
        }

        return "Payment successful";
    }
}
