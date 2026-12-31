package com.example.demo.idempotency.service;

import com.example.demo.idempotency.entity.IdempotencyRecord;
import com.example.demo.idempotency.repository.IdempotencyRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class IdempotencyReservationService {

    private final IdempotencyRepository repository;

    public IdempotencyReservationService(
        IdempotencyRepository repository) {
        this.repository = repository;
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public IdempotencyRecord reserve(
        String key, String requestHash) {

        IdempotencyRecord record =
            new IdempotencyRecord(key, requestHash);

        return repository.saveAndFlush(record);
    }

    public IdempotencyRecord findByKey(String key) {
        return repository.findByIdempotencyKey(key)
            .orElseThrow(() ->
                new IllegalStateException(
                    "Idempotency record not found"
                )
            );
    }
}
