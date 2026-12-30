package com.example.demo.interceptor.config;

import com.example.demo.interceptor.interceptor.LoggingMethodInterceptor;
import org.springframework.aop.Advisor;
import org.springframework.aop.Pointcut;
import org.springframework.aop.support.DefaultPointcutAdvisor;
import org.springframework.aop.support.NameMatchMethodPointcut;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AopConfig {

    @Bean
    public Advisor loggingAdvisor(
        LoggingMethodInterceptor interceptor) {

        NameMatchMethodPointcut pointcut =
            new NameMatchMethodPointcut();

        pointcut.addMethodName("createOrder");

        return new DefaultPointcutAdvisor(
            pointcut,
            interceptor
        );
    }
}
