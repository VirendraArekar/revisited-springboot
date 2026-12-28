package com.example.demo.ioc.setter.service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Primary
@Service("cardPaymentService")
public class CardPaymentService extends PaymentService {
    @Override
    public String processPayment(double amount) {
        System.out.println("Card Payment processing: Rs. " + amount);
        return "Card Payment successful";
    }
}
