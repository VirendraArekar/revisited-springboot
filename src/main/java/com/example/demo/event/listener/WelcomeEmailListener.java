package com.example.demo.event.listener;

import com.example.demo.event.event.UserRegisteredEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class WelcomeEmailListener {

    @EventListener
    public void sendWelcomeEmail(UserRegisteredEvent event) {
        System.out.printf(
                "Sending welcome email to %s for user %d%n",
                event.email(),
                event.userId()
        );
    }
}
