package com.example.parkinglot.model;

import java.time.Instant;

public class ParkingTicket {
    private final String ticketId;
    private final Vehicle vehicle;
    private final int floorNumber;
    private final String spotId;
    private final Instant entryTime;

    private TicketStatus status = TicketStatus.ACTIVE;
    private Instant paidTime;

    public ParkingTicket(String ticketId, Vehicle vehicle, int floorNumber, String spotId, Instant entryTime) {
        this.ticketId = ticketId;
        this.vehicle = vehicle;
        this.floorNumber = floorNumber;
        this.spotId = spotId;
        this.entryTime = entryTime;
    }

    public String getTicketId() { return ticketId; }
    public Vehicle getVehicle() { return vehicle; }
    public int getFloorNumber() { return floorNumber; }
    public String getSpotId() { return spotId; }
    public Instant getEntryTime() { return entryTime; }

    public TicketStatus getStatus() { return status; }

    public void markPaid() {
        this.status = TicketStatus.PAID;
        this.paidTime = Instant.now();
    }

    public void close() {
        this.status = TicketStatus.CLOSED;
    }

}
