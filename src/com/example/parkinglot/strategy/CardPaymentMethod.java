package com.example.parkinglot.strategy;

import com.example.parkinglot.model.PaymentStatus;

public class CardPaymentMethod implements PaymentMethod {
    @Override
    public PaymentStatus pay(double amount) {
        return PaymentStatus.SUCCESS;
    }
}
