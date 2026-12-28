package com.example.demo.ioc.setter.repository;

import org.springframework.stereotype.Repository;

@Repository("setterOrderRepository")
public class OrderRepository {
    public String saveOrder() {

        System.out.println("Order saved in database");

        return "ORD1001";
    }
}
