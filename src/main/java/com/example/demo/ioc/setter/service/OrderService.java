package com.example.demo.ioc.setter.service;

import com.example.demo.ioc.setter.repository.OrderRepository;
import lombok.Setter;
import org.springframework.context.annotation.Primary;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Primary
@Service("setterOrderService")
public class OrderService {
    @Setter(onMethod_ = @Autowired)
    private PaymentService paymentService;
    @Setter(onMethod_ = @Autowired)
    private OrderRepository orderRepository;

    // Setter Injection - PaymentService
//    @Autowired
//    public void setPaymentService(PaymentService paymentService) {
//        this.paymentService = paymentService;
//        System.out.println("PaymentService injected");
//    }

    // Setter Injection - OrderRepository
//    @Autowired
//    public void setOrderRepository(OrderRepository orderRepository) {
//        this.orderRepository = orderRepository;
//        System.out.println("OrderRepository injected");
//    }

    public String placeOrder() {
        System.out.println("Placing order...");
        String orderId = orderRepository.saveOrder();
        String paymentStatus = paymentService.processPayment(5000);
        return orderId + " : " + paymentStatus;
    }
}
