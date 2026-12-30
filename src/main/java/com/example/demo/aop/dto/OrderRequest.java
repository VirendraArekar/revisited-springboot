package com.example.demo.aop.dto;

public record OrderRequest(
        Long orderId,
        String productName,
        double amount
) {
}
