package org.example.ParkingLot.ParkingLot;

import org.example.ParkingLot.Entity.Ticket;
import org.example.ParkingLot.Entity.Vehicle;
import org.example.ParkingLot.Payment.Payment;

public class ParkingLot {
    private final ParkingBuilding building;
    private final EntryGate entranceGate;
    private final ExitGate exitGate;

    public ParkingLot(ParkingBuilding building,
                      EntryGate entranceGate,
                      ExitGate exitGate) {
        this.building = building;
        this.entranceGate = entranceGate;
        this.exitGate = exitGate;
    }

    public Ticket vehicleArrives(Vehicle vehicle) {
        return entranceGate.enter(vehicle,building);
    }

    public void vehicleExits(Ticket ticket, Payment payment) {
        exitGate.completeExit(building, ticket, payment);
    }

}
