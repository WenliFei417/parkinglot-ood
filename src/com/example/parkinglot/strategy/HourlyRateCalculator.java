package com.example.parkinglot.strategy;

import com.example.parkinglot.model.Vehicle;

import java.time.Duration;
import java.time.Instant;

public class HourlyRateCalculator implements RateCalculator {
    private final double hourlyRate;

    public HourlyRateCalculator(double hourlyRate) {
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateFee(Vehicle vehicle, Instant entryTime, Instant exitTime) {
        long minutes = Duration.between(entryTime, exitTime).toMinutes();
        long hours = Math.max(1, (minutes + 59) / 60); // round up
        return hours * hourlyRate;
    }
}
