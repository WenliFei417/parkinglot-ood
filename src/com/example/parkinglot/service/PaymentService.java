package com.example.parkinglot.service;

import com.example.parkinglot.model.Payment;
import com.example.parkinglot.model.PaymentStatus;
import com.example.parkinglot.strategy.PaymentMethod;

import java.util.UUID;

public class PaymentService {
    public Payment processPayment(String ticketId, double amount, PaymentMethod method) {
        Payment payment = new Payment(UUID.randomUUID().toString(), ticketId, amount);
        PaymentStatus result = method.pay(amount);
        if (result == PaymentStatus.SUCCESS) payment.markSuccess();
        else payment.markFailed();
        return payment;
    }
}
