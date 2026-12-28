package com.example.demo.ioc.field.service;

import com.example.demo.ioc.field.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service("fieldOrderService")
public class OrderService {

    // Field Injection
    @Autowired
    private PaymentService paymentService;

    // Field Injection
    @Autowired
    private OrderRepository orderRepository;

    public String placeOrder() {
        System.out.println("Placing order...");
        // Save order
        String orderId = orderRepository.saveOrder();
        // Process payment
        String paymentStatus = paymentService.processPayment(5000);
        return orderId + " : " + paymentStatus;
    }
}
