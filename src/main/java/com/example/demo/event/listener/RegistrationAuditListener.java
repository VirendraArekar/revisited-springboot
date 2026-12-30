package com.example.demo.event.listener;

import com.example.demo.event.event.UserRegisteredEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class RegistrationAuditListener {

    @EventListener
    public void recordRegistration(UserRegisteredEvent event) {
        System.out.printf(
                "User registration audited: user %d at %s%n",
                event.userId(),
                event.registeredAt()
        );
    }
}
