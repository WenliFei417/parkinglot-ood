package com.example.parkinglot;

import com.example.parkinglot.boundary.EntryGate;
import com.example.parkinglot.boundary.ExitGate;
import com.example.parkinglot.model.*;
import com.example.parkinglot.service.ParkingLotService;
import com.example.parkinglot.service.PaymentService;
import com.example.parkinglot.strategy.CardPaymentMethod;
import com.example.parkinglot.strategy.FirstFitSpotAssignmentStrategy;
import com.example.parkinglot.strategy.HourlyRateCalculator;

import java.util.Arrays;

public class App {
    public static void main(String[] args) {
        ParkingSpot s1 = new ParkingSpot("A1", SpotType.COMPACT);
        ParkingFloor f1 = new ParkingFloor(1, Arrays.asList(s1));

        ParkingLotService lot = new ParkingLotService(
                Arrays.asList(f1),
                new FirstFitSpotAssignmentStrategy(),
                new HourlyRateCalculator(5.0),
                new PaymentService()
        );

        EntryGate entry = new EntryGate(lot);
        ExitGate exit = new ExitGate(lot);

        ParkingTicket t = entry.onVehicleArrive(new Vehicle("NY-123", VehicleType.CAR));
        System.out.println(lot.findCarLocation(t.getTicketId()));

        Payment p = exit.onTicketScanned(t.getTicketId(), new CardPaymentMethod());
        System.out.println(p.getStatus());
    }
}
