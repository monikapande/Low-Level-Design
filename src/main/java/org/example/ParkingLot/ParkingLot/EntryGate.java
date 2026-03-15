package org.example.ParkingLot.ParkingLot;

import org.example.ParkingLot.Entity.Ticket;
import org.example.ParkingLot.Entity.Vehicle;
import org.example.ParkingLot.Enum.VehicleType;

public class EntryGate {
    public Ticket enter(Vehicle vehicle , ParkingBuilding building){
        return building.allocate(vehicle);
    }

}
