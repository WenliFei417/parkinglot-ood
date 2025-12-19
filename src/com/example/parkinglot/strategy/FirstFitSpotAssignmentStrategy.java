package com.example.parkinglot.strategy;

import com.example.parkinglot.model.ParkingFloor;
import com.example.parkinglot.model.ParkingSpot;
import com.example.parkinglot.model.SpotStatus;
import com.example.parkinglot.model.Vehicle;

import java.util.Optional;

public class FirstFitSpotAssignmentStrategy implements SpotAssignmentStrategy {
    @Override
    public Optional<ParkingSpot> findSpot(ParkingFloor floor, Vehicle vehicle) {
        for (ParkingSpot spot : floor.getSpots()) {
            if (spot.getStatus() == SpotStatus.FREE && spot.canFit(vehicle)) {
                return Optional.of(spot);
            }
        }
        return Optional.empty();
    }
}
