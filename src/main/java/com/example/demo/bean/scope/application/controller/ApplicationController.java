package com.example.demo.bean.scope.application.controller;

import com.example.demo.bean.scope.application.service.ApplicationData;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/scope/applicationScope")
public class ApplicationController {

    private final ApplicationData applicationData;

    public ApplicationController(ApplicationData applicationData) {
        this.applicationData = applicationData;
    }

    @GetMapping("/count")
    public int getCount() {
        return applicationData.increment();
    }
}