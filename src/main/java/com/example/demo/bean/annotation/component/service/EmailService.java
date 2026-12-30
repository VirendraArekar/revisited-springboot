package com.example.demo.bean.annotation.component.service;

import org.springframework.stereotype.Component;

@Component
public class EmailService {

    public EmailService() {
        System.out.println("EmailService Created");
    }

    public void sendEmail(String message) {
        System.out.println("Sending email: " + message);
    }
}
