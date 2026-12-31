package com.example.demo.idempotency.repository;

import java.util.Optional;

import com.example.demo.idempotency.entity.IdempotencyRecord;
import org.springframework.data.jpa.repository.JpaRepository;


public interface IdempotencyRepository
    extends JpaRepository<IdempotencyRecord, Long> {

    Optional<IdempotencyRecord> findByIdempotencyKey(
        String idempotencyKey
    );
}
