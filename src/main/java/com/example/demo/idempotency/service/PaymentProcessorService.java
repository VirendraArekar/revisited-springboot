package com.example.demo.idempotency.service;

import com.example.demo.idempotency.dto.PaymentRequest;
import com.example.demo.idempotency.dto.PaymentResponse;
import com.example.demo.idempotency.entity.IdempotencyRecord;
import com.example.demo.idempotency.entity.Payment;
import com.example.demo.idempotency.repository.IdempotencyRepository;
import com.example.demo.idempotency.repository.PaymentRepository;
import tools.jackson.core.JacksonException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

@Service
public class PaymentProcessorService {

    private final PaymentRepository paymentRepository;
    private final IdempotencyRepository idempotencyRepository;
    private final ObjectMapper objectMapper;

    public PaymentProcessorService(
        PaymentRepository paymentRepository,
        IdempotencyRepository idempotencyRepository,
        ObjectMapper objectMapper) {

        this.paymentRepository = paymentRepository;
        this.idempotencyRepository = idempotencyRepository;
        this.objectMapper = objectMapper;
    }

    @Transactional
    public PaymentResponse process(
        Long recordId,
        PaymentRequest request) {

        IdempotencyRecord record =
            idempotencyRepository.findById(recordId)
                .orElseThrow();

        Payment payment = new Payment(
            request.getUserId(),
            request.getAmount(),
            request.getCurrency()
        );

        paymentRepository.saveAndFlush(payment);

        PaymentResponse response = new PaymentResponse(
            payment.getId(),
            payment.getUserId(),
            payment.getAmount(),
            payment.getCurrency(),
            payment.getStatus()
        );

        try {
            record.setPaymentId(payment.getId());
            record.setResponseBody(
                objectMapper.writeValueAsString(response)
            );
            record.setStatus("COMPLETED");

            idempotencyRepository.save(record);

        } catch (JacksonException ex) {
            throw new IllegalStateException(
                "Unable to store payment response", ex
            );
        }

        return response;
    }
}
