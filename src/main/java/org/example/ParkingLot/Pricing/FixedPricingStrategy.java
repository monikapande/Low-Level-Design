package org.example.ParkingLot.Pricing;

import org.example.ParkingLot.Entity.Ticket;

public class FixedPricingStrategy implements PricingStrategy{
    @Override
    public double calculate(Ticket ticket) {
        return 100;
    }
}
