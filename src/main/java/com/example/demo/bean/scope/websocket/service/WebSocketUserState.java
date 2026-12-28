package com.example.demo.bean.scope.websocket.service;

import jakarta.annotation.PreDestroy;

import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Component;

import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

@Component
@Scope(value = "websocket",proxyMode = ScopedProxyMode.TARGET_CLASS)
public class WebSocketUserState {

    private final String instanceId = UUID.randomUUID().toString();

    private final AtomicInteger messageCount = new AtomicInteger(0);

    private String userName;

    public WebSocketUserState() {
        System.out.println("WebSocket bean created: " + instanceId);
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserName() {
        return userName;
    }

    public int incrementMessageCount() {
        return messageCount.incrementAndGet();
    }

    public String getInstanceId() {
        return instanceId;
    }

    @PreDestroy
    public void destroy() {
        System.out.println("WebSocket bean destroyed: " + instanceId);
    }
}