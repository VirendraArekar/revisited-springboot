package com.example.demo.aop.custom.annotation;

import java.lang.annotation.*;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface LogExecution {

    // Optional description
    String value() default "";

}

