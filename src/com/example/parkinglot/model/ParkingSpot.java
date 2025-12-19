package com.example.parkinglot.model;

public class ParkingSpot {
    private final String spotId;
    private final SpotType spotType;
    private SpotStatus status = SpotStatus.FREE;
    private Vehicle currentVehicle;

    public ParkingSpot(String spotId, SpotType spotType) {
        this.spotId = spotId;
        this.spotType = spotType;
    }

    public String getSpotId() { return spotId; }
    public SpotType getSpotType() { return spotType; }
    public SpotStatus getStatus() { return status; }

    public boolean canFit(Vehicle vehicle) {
        // keep simple; implement mapping later
        return true;
    }

    public void occupy(Vehicle vehicle) {
        this.currentVehicle = vehicle;
        this.status = SpotStatus.OCCUPIED;
    }

    public void free() {
        this.currentVehicle = null;
        this.status = SpotStatus.FREE;
    }
}
