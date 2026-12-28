package com.example.demo.bean.scope.request.controller;

import com.example.demo.bean.scope.request.request.RequestData;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/scope/requestScope")
public class RequestController {

    private final RequestData requestData;

    public RequestController(RequestData requestData) {
        this.requestData = requestData;
    }

    @GetMapping("/id")
    public String getRequestId() {
        return "Request ID: " + requestData.getRequestId();
    }
}
