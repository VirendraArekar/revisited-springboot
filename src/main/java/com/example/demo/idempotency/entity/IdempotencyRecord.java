package com.example.demo.idempotency.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(
    name = "idempotency_records",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uk_idempotency_key",
            columnNames = "idempotency_key"
        )
    }
)
public class IdempotencyRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "idempotency_key", nullable = false, length = 100)
    private String idempotencyKey;

    @Column(nullable = false, length = 64)
    private String requestHash;

    @Column(nullable = false)
    private String status;

    private Long paymentId;

    @Column(columnDefinition = "TEXT")
    private String responseBody;

    private LocalDateTime createdAt;

    public IdempotencyRecord() {
    }

    public IdempotencyRecord(
        String idempotencyKey,
        String requestHash) {

        this.idempotencyKey = idempotencyKey;
        this.requestHash = requestHash;
        this.status = "PROCESSING";
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public String getIdempotencyKey() {
        return idempotencyKey;
    }

    public String getRequestHash() {
        return requestHash;
    }

    public String getStatus() {
        return status;
    }

    public Long getPaymentId() {
        return paymentId;
    }

    public String getResponseBody() {
        return responseBody;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setPaymentId(Long paymentId) {
        this.paymentId = paymentId;
    }

    public void setResponseBody(String responseBody) {
        this.responseBody = responseBody;
    }
}
