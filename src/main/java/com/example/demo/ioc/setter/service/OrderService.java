package com.example.demo.ioc.setter.service;

import com.example.demo.ioc.setter.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Primary
@Service("setterOrderService")
public class OrderService {
    private PaymentService paymentService;
    private OrderRepository orderRepository;

    @Autowired
    public void setPaymentService(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @Autowired
    public void setOrderRepository(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public String placeOrder() {
        System.out.println("Placing order...");
        String orderId = orderRepository.saveOrder();
        String paymentStatus = paymentService.processPayment(5000);
        return orderId + " : " + paymentStatus;
    }
}
