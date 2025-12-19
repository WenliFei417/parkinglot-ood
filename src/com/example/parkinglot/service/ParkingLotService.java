package com.example.parkinglot.service;

import com.example.parkinglot.model.*;
import com.example.parkinglot.strategy.PaymentMethod;
import com.example.parkinglot.strategy.RateCalculator;
import com.example.parkinglot.strategy.SpotAssignmentStrategy;

import java.time.Instant;
import java.util.*;

public class ParkingLotService {
    private final List<ParkingFloor> floors;
    private final SpotAssignmentStrategy spotStrategy;
    private final RateCalculator rateCalculator;
    private final PaymentService paymentService;

    private final Map<String, ParkingTicket> tickets = new HashMap<>();

    public ParkingLotService(List<ParkingFloor> floors,
                             SpotAssignmentStrategy spotStrategy,
                             RateCalculator rateCalculator,
                             PaymentService paymentService) {
        this.floors = floors;
        this.spotStrategy = spotStrategy;
        this.rateCalculator = rateCalculator;
        this.paymentService = paymentService;
    }

    public ParkingTicket issueTicket(Vehicle vehicle) {
        for (ParkingFloor floor : floors) {
            Optional<ParkingSpot> spotOpt = floor.findAndHoldSpot(vehicle, spotStrategy);
            if (spotOpt.isPresent()) {
                ParkingSpot spot = spotOpt.get();
                spot.occupy(vehicle);

                ParkingTicket ticket = new ParkingTicket(
                        UUID.randomUUID().toString(),
                        vehicle,
                        floor.getFloorNumber(),
                        spot.getSpotId(),
                        Instant.now()
                );
                tickets.put(ticket.getTicketId(), ticket);
                return ticket;
            }
        }
        throw new IllegalStateException("Parking lot is full");
    }

    public String findCarLocation(String ticketId) {
        ParkingTicket ticket = getTicketOrThrow(ticketId);
        return "Floor " + ticket.getFloorNumber() + ", Spot " + ticket.getSpotId();
    }

    public Payment checkoutAndPay(String ticketId, PaymentMethod method) {
        ParkingTicket ticket = getTicketOrThrow(ticketId);

        if (ticket.getStatus() == TicketStatus.PAID || ticket.getStatus() == TicketStatus.CLOSED) {
            return new Payment(UUID.randomUUID().toString(), ticketId, 0.0);
        }

        double fee = rateCalculator.calculateFee(ticket.getVehicle(), ticket.getEntryTime(), Instant.now());
        Payment payment = paymentService.processPayment(ticketId, fee, method);

        if (payment.getStatus() == PaymentStatus.SUCCESS) {
            ticket.markPaid();
            releaseSpot(ticket);
            ticket.close();
        }

        return payment;
    }

    private void releaseSpot(ParkingTicket ticket) {
        for (ParkingFloor floor : floors) {
            if (floor.getFloorNumber() == ticket.getFloorNumber()) {
                for (ParkingSpot spot : floor.getSpots()) {
                    if (spot.getSpotId().equals(ticket.getSpotId())) {
                        spot.free();
                        return;
                    }
                }
            }
        }
    }

    private ParkingTicket getTicketOrThrow(String ticketId) {
        ParkingTicket t = tickets.get(ticketId);
        if (t == null) throw new IllegalArgumentException("Invalid ticketId");
        return t;
    }
}
