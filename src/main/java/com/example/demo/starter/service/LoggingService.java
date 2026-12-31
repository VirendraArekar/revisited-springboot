package com.example.demo.starter.service;

import com.example.demo.starter.properties.LoggingProperties;

public class LoggingService {

    private final LoggingProperties properties;

    public LoggingService(LoggingProperties properties) {
        this.properties = properties;
    }

    public void log(String message) {
        if (properties.isEnabled()) {
            System.out.println(
                "[" + properties.getPrefix() + "] " + message
            );
        }
    }
}
