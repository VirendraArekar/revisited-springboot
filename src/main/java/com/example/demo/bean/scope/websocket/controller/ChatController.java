package com.example.demo.bean.scope.websocket.controller;

import com.example.demo.bean.scope.websocket.model.ChatRequest;
import com.example.demo.bean.scope.websocket.model.ChatResponse;
import com.example.demo.bean.scope.websocket.service.WebSocketUserState;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.annotation.SendToUser;
import org.springframework.stereotype.Controller;

@Controller
public class ChatController {

    private final WebSocketUserState userState;

    public ChatController(WebSocketUserState userState) {
        this.userState = userState;
    }

    @MessageMapping("/chat")
    @SendToUser("/queue/replies")
    public ChatResponse processMessage(ChatRequest request) {

        // Store user-specific information
        userState.setUserName(request.getUserName());

        // Increment count for this WebSocket session
        int count = userState.incrementMessageCount();

        System.out.println("User: " + userState.getUserName());

        System.out.println("Message count: " + count);

        System.out.println("Bean ID: " + userState.getInstanceId());

        return new ChatResponse(
                userState.getUserName(),
                request.getMessage(),
                count,
                userState.getInstanceId()
        );
    }
}
