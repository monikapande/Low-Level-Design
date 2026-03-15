package org.example.ParkingLot.ParkingLot;

import org.example.ParkingLot.Entity.ParkingSpot;
import org.example.ParkingLot.Entity.Ticket;
import org.example.ParkingLot.Entity.Vehicle;
import org.example.ParkingLot.Pricing.CostComputation;

import java.util.List;

public class ParkingBuilding {
    List<ParkingLevel> levels;
    public ParkingBuilding(List<ParkingLevel> level, CostComputation costComputation) {
        this.levels = level;
    }

    Ticket allocate(Vehicle vehicle) {
        for (ParkingLevel level : levels) {
            if (level.hasAvailability(vehicle.getVehicleType())) {
                ParkingSpot spot = level.park(vehicle.getVehicleType());
                if (spot != null) {
                    Ticket ticket = new Ticket(vehicle, level, spot);
                    System.out.println("Parking allocated at level: "
                            + level.getLevel()
                            + " spot: " + spot.getSpotId());
                    return ticket;
                }
            }
        }
        throw new RuntimeException("Parking Full");
    }

    void release(Ticket ticket) {
        ticket.getLevel().unpark(
                ticket.getVehicle().getVehicleType(),
                ticket.getSpot()
        );
    }


}
