package com.example.demo.bean.scope.session.controller;

import com.example.demo.bean.scope.session.service.ShoppingCart;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/scope/sessionScope")
public class CartController {

    private final ShoppingCart cart;

    public CartController(ShoppingCart cart) {
        this.cart = cart;
    }

    @PostMapping("/add")
    public List<String> addProduct(
            @RequestParam String product) {

        cart.addProduct(product);

        return cart.getProducts();
    }

    @GetMapping
    public List<String> getCart() {

        return cart.getProducts();
    }
}
