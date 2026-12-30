package com.example.demo.event.service;

import java.time.LocalDateTime;

import com.example.demo.event.event.OrderCreatedEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

@Service("eventOrderService")
public class OrderService {

    private final ApplicationEventPublisher eventPublisher;

    public OrderService(ApplicationEventPublisher eventPublisher) {
        this.eventPublisher = eventPublisher;
    }

    public String createOrder(
            Long orderId,
            String customerEmail,
            String productName,
            int quantity) {

        System.out.println("Creating order...");

        // Simulate saving order in database
        System.out.println("Order saved in database: " + orderId);

        // Create event
        OrderCreatedEvent event = new OrderCreatedEvent(
                orderId,
                customerEmail,
                productName,
                quantity,
                LocalDateTime.now()
        );

        // Publish event
        eventPublisher.publishEvent(event);

        System.out.println("Order creation completed");

        return "Order created successfully";
    }

    // create one another example of event but different group of event

}
