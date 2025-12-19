# Parking Lot (OOD Skeleton) - Java

A clean Object-Oriented Design (OOD) skeleton for the classic **Parking Lot** interview problem.
This project focuses on **core entities, responsibilities, and extensibility points** (strategies), rather than a full production implementation.

## What’s Included

- Core domain models: `Vehicle`, `ParkingSpot`, `ParkingFloor`, `ParkingTicket`, `Payment`
- Status/enums for state transitions
- Extensible strategies:
  - Spot assignment strategy (e.g., First-Fit)
  - Rate calculator (e.g., Hourly)
  - Payment method (e.g., Card)
- Application orchestrator: `ParkingLotService`
- Boundary layer: `EntryGate`, `ExitGate`

## Project Structure

```text
src/
└─ com/example/parkinglot/
   ├─ App.java
   ├─ boundary/
   ├─ model/
   ├─ service/
   └─ strategy/
```

## Design Notes (Interview-Friendly)

- **ParkingLotService** acts as the application-level orchestrator (issue ticket, find car, checkout).
- **Strategies** are interfaces to keep the design extensible:
  - `SpotAssignmentStrategy`
  - `RateCalculator`
  - `PaymentMethod`
- **Gates** (`EntryGate`, `ExitGate`) represent boundary/entry points to the system.

## Extending the Skeleton (Ideas)

- Add more `SpotAssignmentStrategy` implementations (BestFit, Nearest, etc.)
- Implement real `canFit()` mapping between `VehicleType` and `SpotType`
- Add multiple floors and more spot types
- Improve ticket/payment idempotency and error handling
- Add unit tests

## License
For interview practice / learning purposes.
