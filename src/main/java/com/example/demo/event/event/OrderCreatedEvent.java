package com.example.demo.event.event;

import java.time.LocalDateTime;

public record OrderCreatedEvent(
        Long orderId,
        String customerEmail,
        String productName,
        int quantity,
        LocalDateTime createdAt
) {
}