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
    
    public static boolean addCar(String vehicleID) {
        if (searchVehicleID(vehicleID) != null) {
            return false;
        }
        return true;
    }
    
    public static void addCar(String vehicleID, String modelName, double baseRentalPricePerDay, int numberOfSeats) {
        if (vehicleCount >= vehicles.length) {
            System.out.println("\nCan't add more vehicles (Limit 100)!");
            return;
        }
        

        vehicles[vehicleCount] = new Car(vehicleID, modelName, baseRentalPricePerDay, numberOfSeats);
        vehicleCount++;
        System.out.println("\nCar added successfully!");
    }
    
    public static boolean addBike(String vehicleID) {
        if (searchVehicleID(vehicleID) != null) {
            return false;
        }
        return true;
    }
    
    public static void addBike(String vehicleID, String modelName, double baseRentalPricePerDay) {
        if (vehicleCount >= vehicles.length) {
            return;
        }
        

        vehicles[vehicleCount] = new Bike(vehicleID, modelName, baseRentalPricePerDay);
        vehicleCount++;
        System.out.println("\nBike added successfully!");
    }
    
    public static boolean addBus(String vehicleID) {
        if (searchVehicleID(vehicleID) != null) {
            System.out.println("\nError: Vehicle ID already exists.");
            return false;
        }
        
        return true;
    }
    
    public static void addBus(String vehicleID, String modelName, double baseRentalPricePerDay, int passengerCapacity) {
        if (vehicleCount >= vehicles.length) {
            System.out.println("\nCan't add more vehicles (Limit 100)!");
            return;
        }
        

        vehicles[vehicleCount] = new Bus(vehicleID, modelName, baseRentalPricePerDay, passengerCapacity);
        vehicleCount++;
        System.out.println("\nBus added successfully!");
    }
    
    public static boolean addCustomer(String customerID) {
        if (searchCustomerID(customerID) != null) {
            return false;
        }
        return true;
    }
            
    public static void addCustomer(String customerID, String name, String phoneNumber) {
        if (customerCount >= customers.length) {
            System.out.println("\nCan't add more customers (Limit 100)!");
            return;
        }
        

        customers[customerCount] = new Customer(customerID, name, phoneNumber);
        customerCount++;
        System.out.println("\nCustomer added successfully!");
    }

    public static void listVehicles() {
        if (vehicleCount == 0) {
            System.out.println("\nNo vehicles to display.");
            return;
        }
        System.out.println("--- Vehicle List ---");
        for (int i = 0; i < vehicleCount; i++) {
            System.out.println(vehicles[i]);
        }
    }

    public static void listCustomers() {
        if (customerCount == 0) {
            System.out.println("\nNo customers to display.");
            return;
        }
        System.out.println("--- Customer List ---");
        for (int i = 0; i < customerCount; i++) {
            System.out.println(customers[i]);
        }
    }
    
    public static boolean rentVehicle(String vehicleID) {
        Vehicle vehicle = searchVehicleID(vehicleID);
        System.out.println("\nProcessing vehicle ID...");
        try { Thread.sleep(1000); } catch (InterruptedException e) {}
        if (vehicle == null) {
            System.out.println("\nError: Vehicle's ID has not been found.");
            try { Thread.sleep(1000); } catch (InterruptedException e) {}
            return false;
        }
        if (vehicle.isRented()) {
            System.out.println("Error: Vehicle " + vehicleID + " is already rented by customer " + (vehicle.getRentedBy()).getName());
            try { Thread.sleep(1000); } catch (InterruptedException e) {}
            return false;
        }
        return true;
    }
    
    public static boolean rentVehicle(String customerID, boolean determinant) {
        Customer customer = searchCustomerID(customerID);
        System.out.println("\nProcessing customer ID...");
        try { Thread.sleep(1000); } catch (InterruptedException e) {}
        if (customer == null) {
            System.out.println("\nError: Customer's ID has not been found.");
            try { Thread.sleep(1000); } catch (InterruptedException e) {}
            return false;
        }
        System.out.println("\nWelcome " + customer.getName() + ".");
        try { Thread.sleep(1000); } catch (InterruptedException e) {}
        return true;
    }
    
    public static void rentVehicle(String vehicleID, String customerID, int numberOfDays) {
        Vehicle vehicle = searchVehicleID(vehicleID);
        Customer customer = searchCustomerID(customerID);

        vehicle.rent(numberOfDays, customer);
        totalRentals += vehicle.getTotalPrice();
        System.out.println("Vehicle " + vehicleID + " rented successfully to " + customer.getName() + ".");
        System.out.println("Total Price = " + vehicle.getTotalPrice());
    }
    
    public static void returnVehicle(String vehicleID) {
        Vehicle vehicle = searchVehicleID(vehicleID);

        if (vehicle == null) {
            System.out.println("\nError: Vehicle's ID has not been found.");
            return;
        }

        if (!vehicle.isRented()) {
            System.out.println("\nError: Vehicle " + vehicleID + " is not currently rented.");
            return;
        }

        vehicle.returnVehicle();
        System.out.println("Vehicle " + vehicleID + " returned successfully.");
    }
    
}
