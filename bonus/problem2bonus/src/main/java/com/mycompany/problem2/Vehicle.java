package com.mycompany.problem2;

public abstract class Vehicle implements Rentable {

    protected String vehicleID;
    protected String modelName;
    protected double baseRentalPricePerDay;
    protected boolean rented;

    protected Customer rentedBy;
    protected double totalPrice;

    public Vehicle(String vehicleID, String modelName, double baseRentalPricePerDay) {
        this.vehicleID = vehicleID;
        this.modelName = modelName;
        this.baseRentalPricePerDay = baseRentalPricePerDay;
    }

    public String getVehicleID() {
        return vehicleID;
    }

    public String getModelName() {
        return modelName;
    }

    public double getBaseRentalPricePerDay() {
        return baseRentalPricePerDay;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public boolean isRented() {
        return rented;
    }

    public void setRented(boolean rented) {
        this.rented = rented;
    }

    public Customer getRentedBy() {
        return this.rentedBy;
    }

    @Override
    public String toString() {
        return "ID: " + vehicleID + " | Model: " + modelName + " | Price/Day: " + baseRentalPricePerDay + " | Rented: " + rented;
    }

    // abstract method
    public abstract double calculatePrice(int days);

    @Override
    public void rent(int days, Customer c) {
        if (days > 0 && c != null && !rented) {
            this.rented = true;
            this.rentedBy = c;
            this.totalPrice = this.calculatePrice(days);
        }
    }

    @Override
    public void returnVehicle() {
        this.rented = false;
        this.rentedBy = null;
        this.totalPrice = 0.0;
    }
}
