package com.example.demo.bean.scope.websocket.model;

public record ChatResponse(
        String userName,
        String message,
        int messageCount,
        String beanInstanceId
) {
}
