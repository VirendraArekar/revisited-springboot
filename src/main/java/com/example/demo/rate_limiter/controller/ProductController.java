package com.example.demo.rate_limiter.controller;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/rate-limiter/products")
public class ProductController {

    @GetMapping
    public List<Map<String, Object>> getAllProducts() {

        return List.of(
            Map.of(
                "id", 1,
                "name", "Laptop",
                "price", 75000
            ),
            Map.of(
                "id", 2,
                "name", "Mobile",
                "price", 25000
            )
        );
    }

    @GetMapping("/{id}")
    public Map<String, Object> getProductById(
        @PathVariable Long id) {

        return Map.of(
            "id", id,
            "name", "Laptop",
            "price", 75000
        );
    }
}
