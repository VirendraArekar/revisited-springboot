package com.example.demo.interceptor.controller;

import com.example.demo.interceptor.service.OrderService;
import org.springframework.web.bind.annotation.*;

@RestController("interceptorOrderController")
@RequestMapping("/api/interceptor/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public String createOrder() {
        return orderService.createOrder();
    }
}
