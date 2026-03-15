package org.example.ParkingLot.Payment;

public class CashPayment implements Payment{
    @Override
    public boolean pay(double amount) {
        System.out.println("Paid through Cash : {}"+amount);
        return true;
    }
}
