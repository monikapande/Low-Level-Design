package org.example.ParkingLot.Entity;

public class ParkingSpot {

    private Boolean isFree = true;
    private final String spotId;

    public String getSpotId() {
        return spotId;
    }

    public ParkingSpot(String spotId) {
        this.spotId = spotId;
    }
    public void occupySpot(){
        isFree = false;
    }
    public void releaseSpot(){
        isFree = true;
    }
    public Boolean getFree() {
        return isFree;
    }
}
