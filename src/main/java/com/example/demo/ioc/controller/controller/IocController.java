package com.example.demo.ioc.controller.controller;

import com.example.demo.ioc.controller.service.OrderService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ioc/controller-injection")
public class IocController {
    private final OrderService orderService;

    public IocController(OrderService orderService) {

        this.orderService = orderService;
    }

    @PostMapping("/orders")
    public String placeOrder() {
        orderService.placeOrder();
        return "Order successfully placed";
    }
}
