package com.example.demo.bean.scope.websocket.model;

public class ChatRequest {

    private String userName;
    private String message;

    public ChatRequest() {
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
