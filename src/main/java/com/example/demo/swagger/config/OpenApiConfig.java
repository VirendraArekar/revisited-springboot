package com.example.demo.swagger.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.License;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {

        return new OpenAPI()
            .info(new Info()
                .title("Employee Management API")
                .version("1.0.0")
                .description(
                    "REST API documentation for Employee Management"
                )
                .contact(new Contact()
                    .name("Development Team")
                    .email("developer@example.com"))
                .license(new License()
                    .name("Apache 2.0")
                )
            );
    }
}
