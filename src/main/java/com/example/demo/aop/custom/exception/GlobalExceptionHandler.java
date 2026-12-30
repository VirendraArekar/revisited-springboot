package com.example.demo.aop.custom.exception;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleException(
        IllegalArgumentException exception) {

        return ResponseEntity
            .badRequest()
            .body(exception.getMessage());
    }
}
