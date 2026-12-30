package com.example.demo.event.listener;

import com.example.demo.event.event.OrderCreatedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class AuditListener {

    @EventListener
    public void recordAudit(
            OrderCreatedEvent event) {

        System.out.println(
                "AuditListener: Recording order activity"
        );

        System.out.println(
                "Order ID: " + event.orderId()
        );

        System.out.println(
                "Created At: " + event.createdAt()
        );

        System.out.println(
                "Audit record saved"
        );
    }
}
