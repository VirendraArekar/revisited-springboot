package com.example.demo.ioc.field.service;

import org.springframework.stereotype.Service;

@Service("fieldPaymentService")
public class PaymentService {
    public String processPayment(double amount) {
        System.out.println("Payment processing: Rs. " + amount);
        return "Payment successful";
    }
}
