package org.example.ParkingLot.ParkingLot;

import org.example.ParkingLot.Entity.ParkingSpot;
import org.example.ParkingLot.Enum.VehicleType;
import org.example.ParkingLot.SpotManager.ParkingSpotManager;

import java.util.Map;

public class ParkingLevel {
    private  Integer level;
    private final Map<VehicleType, ParkingSpotManager> manager;

    public ParkingLevel(Map<VehicleType, ParkingSpotManager> manager, Integer level) {
        this.manager = manager;
        this.level = level;
    }

    public Integer getLevel(){
        return level;
    }
    public  boolean hasAvailability(VehicleType vehicleType){
        ParkingSpotManager parkingSpotManager = manager.get(vehicleType);
        return parkingSpotManager!= null && parkingSpotManager.hasFreeSpot();
    }
    public ParkingSpot park(VehicleType vehicleType){
        ParkingSpotManager parkingSpotManager = manager.get(vehicleType);
        if(parkingSpotManager == null){
            throw new RuntimeException("Parking spot not found");
        }
        return parkingSpotManager.park();
    }
    public void unpark(VehicleType vehicleType, ParkingSpot spot){
        ParkingSpotManager parkingSpotManager = manager.get(vehicleType);
        if(parkingSpotManager != null)
            parkingSpotManager.releaseSpot(spot);
    }

}
