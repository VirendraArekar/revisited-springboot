package com.example.demo.event.listener;

import com.example.demo.event.event.UserRegisteredEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class ProfileSetupListener {

    @EventListener
    public void createProfile(UserRegisteredEvent event) {
        System.out.printf(
                "Creating profile for %s (user %d)%n",
                event.name(),
                event.userId()
        );
    }
}
