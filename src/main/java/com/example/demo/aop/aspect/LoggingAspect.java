package com.example.demo.aop.aspect;

import java.util.Arrays;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    // Pointcut definition
    @Pointcut(
        "execution(* com.example.demo.aop.service.*.*(..))"
    )
    public void serviceLayer() {
    }

    // Executes before method
    @Before("serviceLayer()")
    public void beforeMethod(JoinPoint joinPoint) {

        System.out.println("\n========== BEFORE ==========");

        System.out.println(
            "Method: " +
            joinPoint.getSignature().getName()
        );

        System.out.println(
            "Arguments: " +
            Arrays.toString(joinPoint.getArgs())
        );
    }

    // Executes after method, even if exception occurs
    @After("serviceLayer()")
    public void afterMethod(JoinPoint joinPoint) {

        System.out.println(
            "========== AFTER =========="
        );

        System.out.println(
            "Method completed: " +
            joinPoint.getSignature().getName()
        );
    }

    // Executes only after successful return
    @AfterReturning(
        pointcut = "serviceLayer()",
        returning = "result"
    )
    public void afterReturning(
            JoinPoint joinPoint,
            Object result) {

        System.out.println(
            "========== AFTER RETURNING =========="
        );

        System.out.println(
            "Method: " +
            joinPoint.getSignature().getName()
        );

        System.out.println(
            "Result: " + result
        );
    }

    // Executes when method throws an exception
    @AfterThrowing(
        pointcut = "serviceLayer()",
        throwing = "exception"
    )
    public void afterThrowing(
            JoinPoint joinPoint,
            Throwable exception) {

        System.out.println(
            "========== AFTER THROWING =========="
        );

        System.out.println(
            "Method: " +
            joinPoint.getSignature().getName()
        );

        System.out.println(
            "Exception: " + exception.getMessage()
        );
    }
}
