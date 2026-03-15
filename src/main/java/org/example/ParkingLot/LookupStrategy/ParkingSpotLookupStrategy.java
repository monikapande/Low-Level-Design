package org.example.ParkingLot.LookupStrategy;

import org.example.ParkingLot.Entity.ParkingSpot;

import java.util.List;

public interface ParkingSpotLookupStrategy {
    ParkingSpot findParkingSpot(List<ParkingSpot> parkingSpots);
}
