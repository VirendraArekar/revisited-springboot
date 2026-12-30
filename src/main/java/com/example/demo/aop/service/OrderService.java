package com.example.demo.aop.service;

import org.springframework.stereotype.Service;

@Service("aopOrderService")
public class OrderService {

    public String createOrder(
            Long orderId,
            String productName,
            double amount) {

        System.out.println("Executing OrderService");

        System.out.println(
            "Creating order: " + orderId
        );

        System.out.println(
            "Product: " + productName
        );

        System.out.println(
            "Amount: " + amount
        );

        return "Order created successfully";
    }

    public String getOrder(Long orderId) {

        System.out.println(
            "Fetching order: " + orderId
        );

        return "Order details for " + orderId;
    }

    public void deleteOrder(Long orderId) {

        System.out.println(
            "Deleting order: " + orderId
        );
    }
}
