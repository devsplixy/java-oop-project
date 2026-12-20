package com.mycompany.problem2;

public class RentalManager {

    private static Vehicle[] vehicles = new Vehicle[100];
    private static Customer[] customers = new Customer[100];
    private static int vehicleCount = 0;
    private static int customerCount = 0;
    private static double totalRentals = 0;

    public static Vehicle searchVehicleID(String id) {
        for (int i = 0; i < vehicleCount; i++) {
            if ((vehicles[i].getVehicleID()).equals(id)) {
                return vehicles[i];
            }
        }

        return null;
    }

    public static Customer searchCustomerID(String id) {
        for (int i = 0; i < customerCount; i++) {
            if ((customers[i].getCustomerID()).equals(id)) {
                return customers[i];
            }
        }

        return null;
    }

    public static String addCar(String vehicleID, String modelName, double baseRentalPricePerDay, int numberOfSeats) {
        if (vehicleCount >= vehicles.length) {
            return "Can't add more vehicles (Limit 100)!";
        }
        if (searchVehicleID(vehicleID) != null) {
            return "Error: Vehicle ID already exists.";
        }

        vehicles[vehicleCount] = new Car(vehicleID, modelName, baseRentalPricePerDay, numberOfSeats);
        vehicleCount++;
        return "Car added successfully!";
    }

    public static String addBike(String vehicleID, String modelName, double baseRentalPricePerDay) {
        if (vehicleCount >= vehicles.length) {
            return "Can't add more vehicles (Limit 100)!";
        }
        if (searchVehicleID(vehicleID) != null) {
            return "Error: Vehicle ID already exists.";
        }

        vehicles[vehicleCount] = new Bike(vehicleID, modelName, baseRentalPricePerDay);
        vehicleCount++;
        return "Bike added successfully!";
    }

    public static String addBus(String vehicleID, String modelName, double baseRentalPricePerDay, int passengerCapacity) {
        if (vehicleCount >= vehicles.length) {
            return "Can't add more vehicles (Limit 100)!";
        }
        if (searchVehicleID(vehicleID) != null) {
            return "Error: Vehicle ID already exists.";
        }

        vehicles[vehicleCount] = new Bus(vehicleID, modelName, baseRentalPricePerDay, passengerCapacity);
        vehicleCount++;
        return "Bus added successfully!";
    }

    public static String addCustomer(String customerID, String name, String phoneNumber) {
        if (customerCount >= customers.length) {
            return "Can't add more customers (Limit 100)!";
        }
        if (searchCustomerID(customerID) != null) {
            return "Error: Customer ID already exists.";
        }

        customers[customerCount] = new Customer(customerID, name, phoneNumber);
        customerCount++;
        return "Customer added successfully!";
    }

    public static void listVehicles() {
        if (vehicleCount == 0) {
            System.out.println("No vehicles to display.");
            return;
        }
        System.out.println("--- Vehicle List ---");
        for (int i = 0; i < vehicleCount; i++) {
            System.out.println(vehicles[i]);
        }
    }

    public static void listCustomers() {
        if (customerCount == 0) {
            System.out.println("No customers to display.");
            return;
        }
        System.out.println("--- Customer List ---");
        for (int i = 0; i < customerCount; i++) {
            System.out.println(customers[i]);
        }
    }

    public static String rentVehicle(String vehicleID, String customerID, int numberOfDays) {
        Vehicle vehicle = searchVehicleID(vehicleID);

        if (vehicle == null) {
            return "Error: Vehicle's ID has not been found.";
        }

        if (vehicle.isRented()) {
            return "Error: Vehicle " + vehicleID + " is already rented by customer " + (vehicle.getRentedBy()).getName() + ".";
        }

        Customer customer = searchCustomerID(customerID);
        if (customer == null) {
            return "Error: Customer's ID has not been found.";
        }

        if (numberOfDays <= 0) {
            return "Error: Number of days must be greater than 0.";
        }

        vehicle.rent(numberOfDays, customer);
        totalRentals += vehicle.getTotalPrice();
        return "Vehicle " + vehicleID + " rented successfully to " + customer.getName() + ". Total Price = " + vehicle.getTotalPrice();
    }

    public static String returnVehicle(String vehicleID) {
        Vehicle vehicle = searchVehicleID(vehicleID);

        if (vehicle == null) {
            return "Error: Vehicle's ID has not been found.";
        }

        if (!vehicle.isRented()) {
            return "Error: Vehicle " + vehicleID + " is not currently rented.";
        }

        vehicle.returnVehicle();
        return "Vehicle " + vehicleID + " returned successfully.";
    }

    public static Vehicle[] getVehicles() {
        return vehicles;
    }

    public static Customer[] getCustomers() {
        return customers;
    }

    public static int getVehicleCount() {
        return vehicleCount;
    }

    public static int getCustomerCount() {
        return customerCount;
    }

    public static double getTotalRentals() {
        return totalRentals;
    }
}
