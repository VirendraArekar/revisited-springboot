package com.example.demo.bean.scope.websocket.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    @Override
    public void configureMessageBroker( MessageBrokerRegistry registry) {

        // Messages sent to /topic or /queue
        // can be routed by the broker.
        registry.enableSimpleBroker("/topic", "/queue");

        // Client messages starting with /app
        // are routed to @MessageMapping methods.
        registry.setApplicationDestinationPrefixes("/app");

        // Prefix for user-specific destinations.
        registry.setUserDestinationPrefix("/user");
    }

    @Override
    public void registerStompEndpoints( StompEndpointRegistry registry) {
        registry.addEndpoint("/ws")
                .setAllowedOriginPatterns(
                        "null",
                        "http://localhost:*",
                        "http://127.0.0.1:*");
    }
}
