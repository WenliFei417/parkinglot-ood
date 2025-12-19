package com.example.parkinglot.model;

import java.time.Instant;

public class Payment {
    private final String paymentId;
    private final String ticketId;
    private final double amount;
    private final Instant createdAt;
    private PaymentStatus status;

    public Payment(String paymentId, String ticketId, double amount) {
        this.paymentId = paymentId;
        this.ticketId = ticketId;
        this.amount = amount;
        this.createdAt = Instant.now();
        this.status = PaymentStatus.INITIATED;
    }

    public String getPaymentId() { return paymentId; }
    public String getTicketId() { return ticketId; }
    public double getAmount() { return amount; }
    public PaymentStatus getStatus() { return status; }

    public void markSuccess() {
        this.status = PaymentStatus.SUCCESS;
    }
    public void markFailed() {
        this.status = PaymentStatus.FAILED;
    }
}
