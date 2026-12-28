package com.example.demo.ioc.field.repository;

import org.springframework.stereotype.Repository;

@Repository("fieldOrderRepository")
public class OrderRepository {
    public String saveOrder() {
        System.out.println("Order saved in database");
        return "ORD1001";
    }
}
