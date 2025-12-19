package com.example.parkinglot.strategy;

import com.example.parkinglot.model.Vehicle;

import java.time.Instant;

public interface RateCalculator {
    double calculateFee(Vehicle vehicle, Instant entryTime, Instant exitTime);
}
