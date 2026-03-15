package org.example.ParkingLot.Payment;

public class UPIPayment implements Payment{
    @Override
    public boolean pay(double amount) {
        System.out.println("Paid through UPI : {}"+amount);
        return true;
    }
}
