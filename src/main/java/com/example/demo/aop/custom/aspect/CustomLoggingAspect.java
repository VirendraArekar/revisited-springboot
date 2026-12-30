package com.example.demo.aop.custom.aspect;

import com.example.demo.aop.custom.annotation.LogExecution;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class CustomLoggingAspect {

    @Around("@annotation(logExecution)")
    public Object logExecution(
        ProceedingJoinPoint joinPoint,
        LogExecution logExecution)
        throws Throwable {

        // 1. Get method name
        String methodName =
            joinPoint.getSignature().getName();

        // 2. Get annotation message
        String message = logExecution.value();

        // 3. Get method arguments
        Object[] arguments = joinPoint.getArgs();

        System.out.println("\n========== AOP START ==========");

        System.out.println("Message: " + message);

        System.out.println("Method: " + methodName);

        System.out.println("Arguments: "
            + java.util.Arrays.toString(arguments));

        // 4. Capture start time
        long startTime = System.currentTimeMillis();

        try {

            // 5. Execute actual business method
            Object result = joinPoint.proceed();

            // 6. Log return value
            System.out.println("Result: " + result);

            return result;

        } catch (Throwable exception) {

            // 7. Log exception
            System.out.println(
                "Exception: " + exception.getMessage()
            );

            throw exception;

        } finally {

            // 8. Calculate execution time
            long endTime = System.currentTimeMillis();

            long executionTime = endTime - startTime;

            System.out.println(
                "Execution Time: " + executionTime + " ms"
            );

            System.out.println("========== AOP END ==========\n");
        }
    }
}
