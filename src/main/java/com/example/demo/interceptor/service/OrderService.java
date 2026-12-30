package com.example.demo.interceptor.service;

import org.springframework.stereotype.Service;

@Service("InterceptorOrderService")
public class OrderService {

    public String createOrder() {

        System.out.println("Executing business logic...");

        return "Order created successfully";
    }
}
