package com.mycompany.problem2;

public class Bus extends Vehicle {

    private int passengerCapacity;

    public Bus(String vehicleID, String modelName, double baseRentalPricePerDay, int passengerCapacity) {
        super(vehicleID, modelName, baseRentalPricePerDay);
        this.passengerCapacity = passengerCapacity;
    }

    public int getPassengerCapacity() {
        return passengerCapacity;
    }

    @Override
    public double calculatePrice(int days) {
        return this.baseRentalPricePerDay * days + passengerCapacity * 20;
    }
}
