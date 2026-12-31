package com.example.demo.idempotency.exception;

public class IdempotencyConflictException
    extends RuntimeException {

    public IdempotencyConflictException(String message) {
        super(message);
    }
}
