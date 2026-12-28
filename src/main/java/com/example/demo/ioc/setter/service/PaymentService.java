package com.example.demo.ioc.setter.service;

import org.springframework.stereotype.Service;

@Service("setterPaymentService")
public class PaymentService {
    public String processPayment(double amount) {
        System.out.println("Payment processing: Rs. " + amount);
        return "Payment successful";
    }
}
