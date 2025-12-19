package com.example.parkinglot.boundary;

import com.example.parkinglot.model.Payment;
import com.example.parkinglot.service.ParkingLotService;
import com.example.parkinglot.strategy.PaymentMethod;

public class ExitGate {
    private final ParkingLotService parkingLotService;

    public ExitGate(ParkingLotService parkingLotService) {
        this.parkingLotService = parkingLotService;
    }

    public Payment onTicketScanned(String ticketId, PaymentMethod method) {
        return parkingLotService.checkoutAndPay(ticketId, method);
    }
}
