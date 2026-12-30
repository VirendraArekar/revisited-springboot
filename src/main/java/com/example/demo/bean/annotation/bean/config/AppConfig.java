package com.example.demo.bean.annotation.bean.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration("restClientConfiguration")
public class AppConfig {

    @Bean
    public RestClient restClient() {
        return RestClient.create();
    }
}
