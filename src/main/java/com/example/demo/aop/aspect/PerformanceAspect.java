package com.example.demo.aop.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class PerformanceAspect {

    @Around(
        "execution(* com.example.demo.aop.service.*.*(..))"
    )
    public Object measureExecutionTime(
            ProceedingJoinPoint joinPoint) throws Throwable {

        long startTime = System.currentTimeMillis();

        System.out.println(
            "Performance monitoring started: " +
            joinPoint.getSignature().getName()
        );

        try {

            // Execute actual business method
            Object result = joinPoint.proceed();

            return result;

        } finally {

            long endTime = System.currentTimeMillis();

            System.out.println(
                "Execution time: " +
                (endTime - startTime) +
                " ms"
            );
        }
    }
}
