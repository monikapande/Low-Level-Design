package org.example.ParkingLot;

import org.example.ParkingLot.Entity.ParkingSpot;
import org.example.ParkingLot.Entity.Ticket;
import org.example.ParkingLot.Entity.Vehicle;
import org.example.ParkingLot.Enum.VehicleType;
import org.example.ParkingLot.LookupStrategy.ParkingSpotLookupStrategy;
import org.example.ParkingLot.LookupStrategy.RandomParkingSpotLookupStrategy;
import org.example.ParkingLot.ParkingLot.*;
import org.example.ParkingLot.Payment.CashPayment;
import org.example.ParkingLot.Payment.UPIPayment;
import org.example.ParkingLot.Pricing.CostComputation;
import org.example.ParkingLot.Pricing.FixedPricingStrategy;
import org.example.ParkingLot.SpotManager.FourWheelerPArkingSpotManager;
import org.example.ParkingLot.SpotManager.ParkingSpotManager;
import org.example.ParkingLot.SpotManager.TwoWheelerParkingSpot;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ParkingLotClient {
    public void runParkingLot(){
        ParkingSpotLookupStrategy strategy = new RandomParkingSpotLookupStrategy();

        Map<VehicleType, ParkingSpotManager> levelOneManagers = new HashMap<>();
        levelOneManagers.put(VehicleType.TWO_WHEELER,
                new TwoWheelerParkingSpot(List.of(new ParkingSpot("L1-S1"),
                        new ParkingSpot("L1-S2")), strategy));

        levelOneManagers.put(VehicleType.FOUR_WHEELER,
                new FourWheelerPArkingSpotManager(List.of(new ParkingSpot("L1-S3")), strategy));

        ParkingLevel level1 = new ParkingLevel(
                levelOneManagers, 1
        );

        Map<VehicleType, ParkingSpotManager> levelTwoManagers = new HashMap<>();
        levelTwoManagers.put(VehicleType.TWO_WHEELER,
                new TwoWheelerParkingSpot(List.of(new ParkingSpot("L2-S1")), strategy));

        levelTwoManagers.put(VehicleType.FOUR_WHEELER,
                new FourWheelerPArkingSpotManager(List.of(new ParkingSpot("L2-S2"),
                        new ParkingSpot("L2-S3")), strategy));


        ParkingLevel level2 = new ParkingLevel(
                levelTwoManagers,2
        );

        ParkingBuilding parkingBuilding =
                new ParkingBuilding(
                        List.of(level1, level2),
                        new CostComputation(new FixedPricingStrategy())
                );

        ParkingLot parkingLot = new ParkingLot(
                parkingBuilding,
                new EntryGate(),
                new ExitGate(new CostComputation(new FixedPricingStrategy()))
        );


        Vehicle bike = new Vehicle(VehicleType.TWO_WHEELER,"BIKE-101");
        Vehicle car = new Vehicle(VehicleType.FOUR_WHEELER,"CAR-201");

        Ticket t1 = parkingLot.vehicleArrives(bike);
        Ticket t2 = parkingLot.vehicleArrives(car);

        parkingLot.vehicleExits(t1, new CashPayment());
        parkingLot.vehicleExits(t2, new UPIPayment());

    }
}
