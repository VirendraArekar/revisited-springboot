package com.example.demo.ioc.setter.controller;

import com.example.demo.ioc.setter.service.OrderService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController("setterOrderController")
@RequestMapping("/api/ioc/setter-injection")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/orders")
    public String placeOrder() {
        return orderService.placeOrder();
    }
}
