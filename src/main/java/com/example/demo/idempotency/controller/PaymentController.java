package com.example.demo.idempotency.controller;

import com.example.demo.idempotency.dto.PaymentRequest;
import com.example.demo.idempotency.dto.PaymentResponse;
import com.example.demo.idempotency.service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/idempotency/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping
    public ResponseEntity<PaymentResponse> createPayment(

        @RequestHeader("Idempotency-Key") String idempotencyKey,

        @Valid @RequestBody PaymentRequest request) {

        PaymentResponse response =
            paymentService.createPayment(
                idempotencyKey,
                request
            );

        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(response);
    }
}
