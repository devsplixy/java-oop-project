package com.mycompany.problem2;

import java.util.Scanner;

public class RentalManager {

    private static Vehicle[] vehicles = new Vehicle[100];
    private static Customer[] customers = new Customer[100];
    private static int vehicleCount = 0;
    private static int customerCount = 0;
    private static double totalRentals;

    // Search methods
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

    // Option: 1, 2, 3
    public static void addVehicle(int userOption, Scanner input) {
       if (vehicleCount >= vehicles.length) {
           System.out.println("Error: maximum cars have been reached.");
       }
        else {
            switch (userOption) {
                // Car (option 1)
                case 1: {
                    System.out.print("Enter Car ID: ");
                    String vehicleID = input.next();
                    input.nextLine();
                    System.out.print("Enter Model: ");
                    String modelName = input.nextLine();
                    System.out.print("Enter Base Price Per Day: EGP");
                    double baseRentalPricePerDay = input.nextDouble();
                    System.out.print("Enter Number of Seats: ");
                    int numberOfSeats = input.nextInt();

                    vehicles[vehicleCount] = new Car(vehicleID, modelName, baseRentalPricePerDay, numberOfSeats);
                    System.out.println("Car added successfully!");
                    break;
                }

                // Bike (option 2)
                case 2: {
                    System.out.print("Enter Bike ID: ");
                    String vehicleID = input.next();
                    input.nextLine();
                    System.out.print("Enter Model: ");
                    String modelName = input.nextLine();
                    System.out.print("Enter Base Price Per Day: EGP");
                    double baseRentalPricePerDay = input.nextDouble();

                    vehicles[vehicleCount] = new Bike(vehicleID, modelName, baseRentalPricePerDay);
                    System.out.println("\nBike added successfully!");
                    break;
                }

                // Bus (option 3)
                case 3: {
                    System.out.print("Enter Bus ID: ");
                    String vehicleID = input.next();
                    input.nextLine();
                    System.out.print("Enter Model: ");
                    String modelName = input.nextLine();
                    System.out.print("Enter Base Price Per Day: EGP");
                    double baseRentalPricePerDay = input.nextDouble();
                    System.out.print("Enter Capacity: ");
                    int passengerCapacity = input.nextInt();

                    vehicles[vehicleCount] = new Bus(vehicleID, modelName, baseRentalPricePerDay, passengerCapacity);
                    System.out.println("\nBus added successfully!");
                    break;
                }
            }

           vehicleCount++;
       }
    }

    // Option: 4
    public static void addCustomer(Scanner input) {
        if (customerCount > customers.length) {
            System.out.println("Error: maximum customers have been reached.");
        }
        else {
            System.out.print("Enter Customer ID: ");
            String customerID = input.next();
            input.nextLine();
            System.out.print("Enter Customer Name: ");
            String name = input.nextLine();
            System.out.print("Enter Customer Phone: ");
            String phoneNumber = input.next();

            customers[customerCount] = new Customer(customerID, name, phoneNumber);
            System.out.println("\nCustomer added successfully!");
            customerCount++;
        }
    }

    // Option: 5
    public static void listVehicles() {
        System.out.println("--- Vehicle List ---");
        for (Vehicle vehicle : vehicles) {
            if (vehicle != null)
                System.out.println(vehicle);
        }
    }

    // Option: 6
    public static void listCustomers() {
        System.out.println("--- Customer List ---");
        for (Customer customer : customers) {
            if (customer != null)
                System.out.println(customer);
        }
    }

    // Option: 7
    public static void rentVehicle(Scanner input) {
        System.out.print("Enter Vehicle ID to rent: ");
        String vehicleID = input.next();
        Vehicle vehicle = searchVehicleID(vehicleID);

        try {
            System.out.println("Processing ID...\n");
            Thread.sleep(1000);
        } catch (InterruptedException e) { return; }

        if (vehicle == null) {
            System.out.println("Error: Vehicle's ID has not been found.\n");
            return;
        }

        // Guard Clause: check if rented
        if (vehicle != null && vehicle.isRented()) {
            System.out.println("Error: Vehicle " + vehicleID + " is already rented by customer " + (vehicle.getRentedBy()).getName());
        }

        else {
            System.out.println("Vehicle is Available!\n");
            System.out.print("Enter Customer ID: ");
            String customerID = input.next();
            Customer customer = searchCustomerID(customerID);

            if (customer == null) {
                System.out.println("Error: Customer's ID has not been found.\n");
                return;
            }

            System.out.println("\nWelcome " + customer.getName() + ".");
            System.out.print("Enter number of days: ");
            int numberOfDays = input.nextInt();

            if (vehicle != null && customer != null) {
                vehicle.rent(numberOfDays, customer);
                System.out.println("\nVehicle " + vehicleID + " rented successfully to " + customer.getName() + ".");
                System.out.println("Total Price: EGP" + vehicle.getTotalPrice());
            }
        }
    }

    // Option: 8
    public static void returnVehicle(Scanner input) {
        System.out.print("Enter Vehicle ID to return: ");
        String vehicleID = input.next();

        Vehicle vehicle = searchVehicleID(vehicleID);

        if (vehicle != null) {
            vehicle.returnVehicle();
            System.out.println("Vehicle " + vehicleID + " returned successfully.");
        }
    }
}
