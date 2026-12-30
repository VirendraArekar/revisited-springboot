package com.example.demo.bean.annotation.configuration.config;

import com.example.demo.bean.annotation.configuration.service.EmailService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration("emailServiceConfiguration")
public class AppConfig {

    @Bean("configuredEmailService")
    public EmailService emailService() {
        return new EmailService();
    }
}
