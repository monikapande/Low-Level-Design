package org.example.ParkingLot.LookupStrategy;

import org.example.ParkingLot.Entity.ParkingSpot;

import java.util.List;

public class RandomParkingSpotLookupStrategy implements ParkingSpotLookupStrategy{

    @Override
    public ParkingSpot findParkingSpot(List<ParkingSpot> parkingSpots) {
        for(ParkingSpot parkingSpot : parkingSpots){
            if(parkingSpot.getFree()){
                return parkingSpot;
            }
        }
        return null;

    }
}
