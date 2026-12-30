package com.example.demo.aop.controller;

import org.springframework.web.bind.annotation.*;

import com.example.demo.aop.service.OrderService;
import com.example.demo.aop.service.PaymentService;
import com.example.demo.aop.dto.OrderRequest;

@RestController("aopOrderController")
@RequestMapping("/api/aop/orders")
public class OrderController {

    private final OrderService orderService;

    private final PaymentService paymentService;

    public OrderController(
            OrderService orderService,
            PaymentService paymentService) {

        this.orderService = orderService;
        this.paymentService = paymentService;
    }

    @PostMapping
    public String createOrder(
            @RequestBody OrderRequest request) {

        String orderResult = orderService.createOrder(
                request.orderId(),
                request.productName(),
                request.amount()
        );

        String paymentResult = paymentService.processPayment(
                request.orderId(),
                request.amount()
        );

        return orderResult + " | " + paymentResult;
    }

    @GetMapping("/{id}")
    public String getOrder(@PathVariable Long id) {

        return orderService.getOrder(id);
    }

    @DeleteMapping("/{id}")
    public String deleteOrder(@PathVariable Long id) {

        orderService.deleteOrder(id);

        return "Order deleted";
    }
}
