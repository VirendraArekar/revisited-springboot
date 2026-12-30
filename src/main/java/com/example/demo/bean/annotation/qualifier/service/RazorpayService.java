package com.example.demo.bean.annotation.qualifier.service;

import org.springframework.stereotype.Service;

@Service("razorpayService")
public class RazorpayService implements PaymentService {

    @Override
    public void pay() {
        System.out.println("Razorpay Payment");
    }
}
