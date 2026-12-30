package com.example.demo.bean.annotation.service.service;

import org.springframework.stereotype.Service;

@Service
public class OrderService {

    public String placeOrder() {
        return "Order placed successfully";
    }
}