package com.example.demo.bean.annotation.qualifier.service;

interface PaymentService {
    public default void pay(){
        System.out.println("Stripe Payment");
    }
}
