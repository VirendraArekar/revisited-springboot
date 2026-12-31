package com.example.demo.starter.configuration;

import com.example.demo.starter.properties.LoggingProperties;
import com.example.demo.starter.service.LoggingService;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

@AutoConfiguration
@EnableConfigurationProperties(LoggingProperties.class)
@ConditionalOnProperty(
    prefix = "viru.logging",
    name = "enabled",
    havingValue = "true",
    matchIfMissing = true
)
public class LoggingAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean
    public LoggingService loggingService(
        LoggingProperties properties) {

        return new LoggingService(properties);
    }
}
