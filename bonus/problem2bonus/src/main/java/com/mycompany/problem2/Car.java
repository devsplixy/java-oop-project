package com.mycompany.problem2;

public class Car extends Vehicle {

    private int numberOfSeats;

    public Car(String vehicleID, String modelName, double baseRentalPricePerDay, int numberOfSeats) {
        super(vehicleID, modelName, baseRentalPricePerDay);
        this.numberOfSeats = numberOfSeats;
    }

    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    @Override
    public double calculatePrice(int days) {
        return this.baseRentalPricePerDay * days + numberOfSeats * 10;
    }
}
