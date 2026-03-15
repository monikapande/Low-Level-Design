package org.example.ParkingLot.SpotManager;

import org.example.ParkingLot.Entity.ParkingSpot;
import org.example.ParkingLot.Entity.Vehicle;
import org.example.ParkingLot.LookupStrategy.ParkingSpotLookupStrategy;

import java.util.HashMap;
import java.util.List;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ParkingSpotManager {
    protected  final List<ParkingSpot> parkingSpotList;
    protected final ParkingSpotLookupStrategy parkingSpotLookupStrategy;
    ReentrantLock lock = new ReentrantLock();

    public ParkingSpotManager(List<ParkingSpot> parkingSpotList, ParkingSpotLookupStrategy parkingSpotLookupStrategy) {
        this.parkingSpotList = parkingSpotList;
        this.parkingSpotLookupStrategy = parkingSpotLookupStrategy;
    }

    public ParkingSpot park(){
        lock.lock();
        try {
            ParkingSpot spot = parkingSpotLookupStrategy.findParkingSpot(parkingSpotList);
            if(spot == null){
                throw  new RuntimeException("Parking Spot not found");
            }
            spot.occupySpot();
            return spot;
        }
        finally {
            lock.unlock();
        }
    }
    public void releaseSpot(ParkingSpot spot){
        lock.lock();
        try {
            spot.releaseSpot();
        }
        finally {
            lock.unlock();
        }
    }

    public Boolean hasFreeSpot(){
        lock.lock();
        try {
            return parkingSpotList.stream().anyMatch(ParkingSpot::getFree);
        }
        finally {
            lock.unlock();
        }
    }
}
