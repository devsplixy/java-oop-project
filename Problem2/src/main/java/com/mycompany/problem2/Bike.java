package com.mycompany.problem2;

public class Bike extends Vehicle {

    public Bike(String vehicleID, String modelName, double baseRentalPricePerDay) {
        super(vehicleID, modelName, baseRentalPricePerDay);
    }

    @Override
    public double calculatePrice(int days) {
        if (days <= 7) {
            return this.baseRentalPricePerDay * days;
        }
        else {
            return this.baseRentalPricePerDay * 7 + (this.baseRentalPricePerDay * (days - 7)) * 0.75;
        }
    }
}
