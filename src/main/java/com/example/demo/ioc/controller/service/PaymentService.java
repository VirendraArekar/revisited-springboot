package com.example.demo.ioc.controller.service;

import org.springframework.stereotype.Service;

@Service("constructorPaymentService")
public class PaymentService {
    public void makePayment() {
        System.out.println("Payment processing...");
    }
}
