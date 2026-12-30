package com.example.demo.circular_dependency.controller;

import com.example.demo.circular_dependency.service.OrderService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/circular-dependency")
public class CircularController {
    private final OrderService orderService;

    public CircularController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/{orderId}")
    public String placeOrder(@PathVariable Long orderId) {
        return orderService.placeOrder(orderId);
    }
}
