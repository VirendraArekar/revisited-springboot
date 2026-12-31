package com.example.demo.idempotency.service;

import com.example.demo.idempotency.dto.PaymentRequest;
import com.example.demo.idempotency.dto.PaymentResponse;
import com.example.demo.idempotency.entity.IdempotencyRecord;
import com.example.demo.idempotency.exception.IdempotencyConflictException;
import tools.jackson.core.JacksonException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

@Service("idempotencyPaymentService")
public class PaymentService {

    private final IdempotencyReservationService reservationService;
    private final PaymentProcessorService processorService;
    private final ObjectMapper objectMapper;

    public PaymentService(
        IdempotencyReservationService reservationService,
        PaymentProcessorService processorService,
        ObjectMapper objectMapper) {

        this.reservationService = reservationService;
        this.processorService = processorService;
        this.objectMapper = objectMapper;
    }

    public PaymentResponse createPayment(
        String key,
        PaymentRequest request) {

        String requestHash = generateHash(request);

        IdempotencyRecord record;

        try {
            record = reservationService.reserve(key, requestHash);

        } catch (DataIntegrityViolationException ex) {

            record = reservationService.findByKey(key);

            if (!record.getRequestHash().equals(requestHash)) {
                throw new IdempotencyConflictException(
                    "Idempotency key already used with different request"
                );
            }

            if ("COMPLETED".equals(record.getStatus())) {
                try {
                    return objectMapper.readValue(
                        record.getResponseBody(),
                        PaymentResponse.class
                    );
                } catch (JacksonException e) {
                    throw new IllegalStateException(
                        "Unable to read stored payment response", e
                    );
                }
            }

            throw new IdempotencyConflictException(
                "Payment is already being processed"
            );
        }

        return processorService.process(record.getId(), request);
    }

    private String generateHash(PaymentRequest request) {

        try {
            String json = objectMapper.writeValueAsString(request);

            MessageDigest digest =
                MessageDigest.getInstance("SHA-256");

            byte[] hash = digest.digest(
                json.getBytes(StandardCharsets.UTF_8)
            );

            return HexFormat.of().formatHex(hash);

        } catch (JacksonException | NoSuchAlgorithmException ex) {

            throw new IllegalStateException(
                "Unable to generate request hash", ex
            );
        }
    }
}
