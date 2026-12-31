package com.example.demo.idempotency.repository;

import com.example.demo.idempotency.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository
    extends JpaRepository<Payment, Long> {
}
