package com.example.demo.event.service;

import com.example.demo.event.event.UserRegisteredEvent;
import java.time.LocalDateTime;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

@Service("userRegistrationEventService")
public class UserRegistrationService {

    private final ApplicationEventPublisher eventPublisher;
    private final AtomicLong nextUserId = new AtomicLong(1);

    public UserRegistrationService(ApplicationEventPublisher eventPublisher) {
        this.eventPublisher = eventPublisher;
    }

    public String registerUser(String name, String email) {
        long userId = nextUserId.getAndIncrement();
        System.out.println("Registering user: " + userId);

        eventPublisher.publishEvent(new UserRegisteredEvent(
                userId,
                name,
                email,
                LocalDateTime.now()
        ));

        return "User registered successfully with ID: " + userId;
    }
}
