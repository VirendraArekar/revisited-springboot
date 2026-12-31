package com.example.demo.idempotency.dto;

import java.math.BigDecimal;

public class PaymentResponse {

    private Long paymentId;
    private Long userId;
    private BigDecimal amount;
    private String currency;
    private String status;

    public PaymentResponse(
        Long paymentId,
        Long userId,
        BigDecimal amount,
        String currency,
        String status) {

        this.paymentId = paymentId;
        this.userId = userId;
        this.amount = amount;
        this.currency = currency;
        this.status = status;
    }

    public Long getPaymentId() {
        return paymentId;
    }

    public Long getUserId() {
        return userId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getCurrency() {
        return currency;
    }

    public String getStatus() {
        return status;
    }
}
