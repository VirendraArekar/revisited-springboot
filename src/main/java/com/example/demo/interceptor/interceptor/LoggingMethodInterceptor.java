package com.example.demo.interceptor.interceptor;

import org.aopalliance.intercept.MethodInterceptor;
import org.aopalliance.intercept.MethodInvocation;
import org.springframework.stereotype.Component;

@Component
public class LoggingMethodInterceptor
    implements MethodInterceptor {

    @Override
    public Object invoke(MethodInvocation invocation)
        throws Throwable {

        long startTime = System.currentTimeMillis();

        System.out.println("Before method execution");

        try {

            Object result = invocation.proceed();

            System.out.println("After method execution");

            return result;

        } catch (Throwable exception) {

            System.out.println("Exception: "
                + exception.getMessage());

            throw exception;

        } finally {

            long executionTime =
                System.currentTimeMillis() - startTime;

            System.out.println(
                "Execution time: " + executionTime + " ms"
            );
        }
    }
}
