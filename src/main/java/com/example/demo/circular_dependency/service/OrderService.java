package com.example.demo.circular_dependency.service;

import com.example.demo.circular_dependency.repository.OrderRepository;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

@Service("circularOrderService")
public class OrderService {

    private final PaymentService paymentService;
    private final OrderRepository orderRepository;

    public OrderService(
            @Lazy PaymentService paymentService,
            OrderRepository orderRepository) {

        this.paymentService = paymentService;
        this.orderRepository = orderRepository;
    }

    public String placeOrder(Long orderId) {
        System.out.println("OrderService: Placing order");

        orderRepository.saveOrder(orderId);
        paymentService.processPayment(orderId);
        updateOrderStatus(orderId);

        return "Order placed successfully";
    }

    public void updateOrderStatus(Long orderId) {
        System.out.println("OrderService: Updating order status for " + orderId);
    }
}
