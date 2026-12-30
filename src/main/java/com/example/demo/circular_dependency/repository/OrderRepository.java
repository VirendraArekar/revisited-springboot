package com.example.demo.circular_dependency.repository;

import org.springframework.stereotype.Repository;

@Repository("circularOrderRepository")
public class OrderRepository {

    public String saveOrder(Long orderId) {
        System.out.println("Saving order in database: " + orderId);

        return "Order saved successfully";
    }
}
