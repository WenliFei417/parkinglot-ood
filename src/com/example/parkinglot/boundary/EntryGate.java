package com.example.parkinglot.boundary;

import com.example.parkinglot.model.ParkingTicket;
import com.example.parkinglot.model.Vehicle;
import com.example.parkinglot.service.ParkingLotService;

public class EntryGate {
    private final ParkingLotService parkingLotService;

    public EntryGate(ParkingLotService parkingLotService) {
        this.parkingLotService = parkingLotService;
    }

    public ParkingTicket onVehicleArrive(Vehicle vehicle) {
        return parkingLotService.issueTicket(vehicle);
    }
}
