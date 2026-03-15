package org.example.ParkingLot.SpotManager;

import org.example.ParkingLot.Entity.ParkingSpot;
import org.example.ParkingLot.LookupStrategy.ParkingSpotLookupStrategy;

import java.util.List;

public class TwoWheelerParkingSpot extends ParkingSpotManager{

    public TwoWheelerParkingSpot(List<ParkingSpot> parkingSpotList, ParkingSpotLookupStrategy parkingSpotLookupStrategy) {
        super(parkingSpotList, parkingSpotLookupStrategy);
    }
}
