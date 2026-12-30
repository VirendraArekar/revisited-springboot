package com.example.demo.bean.annotation.qualifier.service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service("stripeService")
@Primary
public class StripeService implements PaymentService {

    @Override
    public void pay() {
        System.out.println("Stripe Payment");
    }
}
