package com.example.demo.ioc.field.controller;

import com.example.demo.ioc.field.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController("fieldOrderController")
@RequestMapping("/api/ioc/field-injection")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/orders")
    public String placeOrder() {
        return orderService.placeOrder();
    }
}
