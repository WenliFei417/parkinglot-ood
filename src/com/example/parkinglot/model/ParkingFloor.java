package com.example.parkinglot.model;

import com.example.parkinglot.strategy.SpotAssignmentStrategy;

import java.util.List;
import java.util.Optional;

public class ParkingFloor {
    private final int floorNumber;
    private final List<ParkingSpot> spots;

    public ParkingFloor(int floorNumber, List<ParkingSpot> spots) {
        this.floorNumber = floorNumber;
        this.spots = spots;
    }

    public int getFloorNumber() { return floorNumber; }
    public List<ParkingSpot> getSpots() { return spots; }

    public synchronized Optional<ParkingSpot> findAndHoldSpot(
            Vehicle vehicle, SpotAssignmentStrategy strategy) {
        return strategy.findSpot(this, vehicle);
    }
}
