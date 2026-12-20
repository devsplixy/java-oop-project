package com.mycompany.problem2;

import java.util.Scanner;

public class Problem2 {
    static Scanner input = new Scanner(System.in);

    public static void addNewCar() {
        System.out.print("Enter Car ID: ");
        String vehicleID = input.nextLine();
        
        if (!RentalManager.addCar(vehicleID)){
            System.out.println("\nError: Vehicle ID already exists.");
            try { Thread.sleep(1000); } catch (InterruptedException e) {}
            return;
        }
        
        System.out.print("Enter Model: ");
        String modelName = input.nextLine();
        System.out.print("Enter Base Price per Day: EGP");
        
        double baseRentalPricePerDay = input.nextDouble();
        System.out.print("Enter Number of Seats: ");
        
        int numberOfSeats = input.nextInt();
        input.nextLine();

        RentalManager.addCar(vehicleID, modelName, baseRentalPricePerDay, numberOfSeats);
    }

    public static void addNewBike() {
        System.out.print("Enter Bike ID: ");
        String vehicleID = input.nextLine();
        
        if (!RentalManager.addBike(vehicleID)){
            System.out.println("\nError: Vehicle ID already exists.");
            try { Thread.sleep(1000); } catch (InterruptedException e) {}
            return;
        }
        
        System.out.print("Enter Model: ");
        String modelName = input.nextLine();
        System.out.print("Enter Base Price per Day: EGP");
        
        double baseRentalPricePerDay = input.nextDouble();
        input.nextLine();

        RentalManager.addBike(vehicleID, modelName, baseRentalPricePerDay);
    }

    public static void addNewBus() {
        System.out.print("Enter Bus ID: ");
        String vehicleID = input.nextLine();
        
        if (!RentalManager.addBus(vehicleID)){
            System.out.println("\nError: Vehicle ID already exists.");
            try { Thread.sleep(1000); } catch (InterruptedException e) {}
            return;
        }
        
        System.out.print("Enter Model: ");
        String modelName = input.nextLine();
        System.out.print("Enter Base Price per Day: EGP");
        
        double baseRentalPricePerDay = input.nextDouble();
        System.out.print("Enter Capacity: ");
        
        int passengerCapacity = input.nextInt();
        input.nextLine();

        RentalManager.addBus(vehicleID, modelName, baseRentalPricePerDay, passengerCapacity);
    }

    public static void addNewCustomer() {
        System.out.print("Enter Customer ID: ");
        String customerID = input.nextLine();
        
        if (!RentalManager.addCustomer(customerID)){
            System.out.println("\nError: Customer ID already exists.");
            try { Thread.sleep(1000); } catch (InterruptedException e) {}
            return;
        }
        
        System.out.print("Enter Customer Name: ");
        String name = input.nextLine();
        System.out.print("Enter Customer Phone: ");
        String phoneNumber = input.nextLine();

        RentalManager.addCustomer(customerID, name, phoneNumber);
    }

    public static void listAllVehicles() {
        RentalManager.listVehicles();
    }

    public static void listAllCustomers() {
        RentalManager.listCustomers();
    }

    public static void rentVehicle() {
        System.out.print("Enter Vehicle ID to rent: ");
        String vehicleID = input.nextLine();
        if (!(RentalManager.rentVehicle(vehicleID))) { // just to check vehicle ID rentVehicle(string vehicleID)
            return;
        }
        System.out.print("Enter Customer ID: ");
        String customerID = input.nextLine();
        if (!(RentalManager.rentVehicle(customerID, true))) { // just to check customer ID rentVehicle(String customerID, boolean determinant)
            return;
        }
        System.out.print("Enter number of days: ");
        int numberOfDays = input.nextInt();
        if (numberOfDays <= 0) { 
            System.out.println("Error: Number of days must be greater than 0.");
            return;
        }
        input.nextLine();

        RentalManager.rentVehicle(vehicleID, customerID, numberOfDays); // only for creation rentVehicle(String vehicleID, String customerID, int numberOfDays)
        try { Thread.sleep(1000); } catch (InterruptedException e) {}
    }

    public static void returnVehicle() {
        System.out.print("Enter Vehicle ID to return: ");
        String vehicleID = input.nextLine();
        RentalManager.returnVehicle(vehicleID);
    }

    public static void invalidInput() {
        System.out.println("ERROR: Invalid option... Try again!");
    }

    public static void clearScreen() {
        System.out.println("\n=====================================================\n");
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("            -----------------------------");
            System.out.println("                Vehicle Rental System");
            System.out.println("            -----------------------------\n");
            System.out.println("    [1] Add new Car         [2] Add new Bike");
            System.out.println("    [3] Add new Bus         [4] Add new Customer");
            System.out.println("    [5] List all vehicles   [6] List all customers");
            System.out.println("    [7] Rent a vehicle      [8] Return a vehicle");
            System.out.println("                    [0] Exit");
            System.out.print("\nChoose an option: ");

            
            int choice = input.nextInt();
            input.nextLine();
            
            clearScreen();
            switch (choice) {
                case 1:
                    addNewCar();
                    break;
                case 2:
                    addNewBike();
                    break;
                case 3:
                    addNewBus();
                    break;
                case 4:
                    addNewCustomer();
                    break;
                case 5:
                    listAllVehicles();
                    break;
                case 6:
                    listAllCustomers();
                    break;
                case 7:
                    rentVehicle();
                    break;
                case 8:
                    returnVehicle();
                    break;
                case 0:
                    System.out.println("Exiting system... Goodbye!");
                    try { Thread.sleep(1000); } catch (InterruptedException e) {}
                    System.exit(0);
                default:
                    invalidInput();
                    try { Thread.sleep(1000); } catch (InterruptedException e) {}
                    break;
            }

            clearScreen();
        }
    }
}
