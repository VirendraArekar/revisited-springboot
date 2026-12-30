package com.example.demo.event.controller;

import com.example.demo.event.service.UserRegistrationService;
import com.example.demo.event.service.OrderService;
import org.springframework.web.bind.annotation.*;

@RestController("eventOrderController")
@RequestMapping("/api/event")
public class OrderController {

    private final OrderService orderService;
    private final UserRegistrationService registrationService;

    public OrderController(OrderService orderService, UserRegistrationService registrationService) {
        this.orderService = orderService;
        this.registrationService = registrationService;
    }

    @PostMapping("/orders")
    public String createOrder(
            @RequestParam Long orderId,
            @RequestParam String email,
            @RequestParam String product,
            @RequestParam int quantity) {

        return orderService.createOrder(
                orderId,
                email,
                product,
                quantity
        );
    }


    @PostMapping("/registrations")
    public String registerUser(
            @RequestParam String name,
            @RequestParam String email
    ) {
        return registrationService.registerUser(name, email);
    }
}
