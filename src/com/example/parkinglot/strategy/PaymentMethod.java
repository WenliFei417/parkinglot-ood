package com.example.parkinglot.strategy;

import com.example.parkinglot.model.PaymentStatus;

public interface PaymentMethod {
    PaymentStatus pay(double amount);
}
