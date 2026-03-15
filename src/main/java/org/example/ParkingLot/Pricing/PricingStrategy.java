package org.example.ParkingLot.Pricing;

import org.example.ParkingLot.Entity.Ticket;

public interface PricingStrategy {
    double calculate(Ticket ticket);
}
