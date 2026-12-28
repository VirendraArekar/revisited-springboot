package com.example.demo.bean.scope.request.request;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.RequestScope;

import java.util.UUID;

@Component
@RequestScope
public class RequestData {

    private final String requestId;

    public RequestData() {
        this.requestId = UUID.randomUUID().toString();
        System.out.println("RequestData Created: " + requestId);
    }

    public String getRequestId() {
        return requestId;
    }
}
