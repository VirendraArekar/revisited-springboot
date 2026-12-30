package com.example.demo.bean.lifecycle.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean(
        initMethod = "customInit",
        destroyMethod = "customDestroy"
    )
    public LifecycleTask lifecycleTask() {
        return new LifecycleTask();
    }
}