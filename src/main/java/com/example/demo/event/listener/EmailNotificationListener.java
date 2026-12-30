package com.example.demo.event.listener;

import com.example.demo.event.event.OrderCreatedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class EmailNotificationListener {

    @EventListener
    public void sendOrderConfirmation(
            OrderCreatedEvent event) {

        System.out.println(
                "EmailListener: Sending confirmation email"
        );

        System.out.println(
                "Customer: " + event.customerEmail()
        );

        System.out.println(
                "Order ID: " + event.orderId()
        );

        System.out.println(
                "Email sent successfully"
        );
    }
}
