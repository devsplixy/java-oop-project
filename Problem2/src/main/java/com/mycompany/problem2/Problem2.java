package com.mycompany.problem2;

import java.util.Scanner;

public class Problem2 {

    public static void clearScreen() {
        System.out.print("\n================================\n");
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        while(true) {

            System.out.println("            -----------------------------");
            System.out.println("                Vehicle Rental System");
            System.out.println("            -----------------------------\n");
            System.out.println("    [1] Add new Car         [2] Add new Bike");
            System.out.println("    [3] Add new Bus         [4] Add new Customer");
            System.out.println("    [5] List all vehicles   [6] List all customers");
            System.out.println("    [7] Rent a vehicle      [8] Return a vehicle");
            System.out.println("                    [0] Exit");
            System.out.print("\nChoose an option: ");
            int userOption = input.nextInt();
            input.nextLine();

            switch (userOption) {
                case 1: case 2: case 3:
                    RentalManager.addVehicle(userOption, input);
                    break;

                case 4:
                    RentalManager.addCustomer(input);
                    break;

                case 5:
                    RentalManager.listVehicles();
                    break;

                case 6:
                    RentalManager.listCustomers();
                    break;

                case 7:
                    RentalManager.rentVehicle(input);
                    break;

                case 8:
                    RentalManager.returnVehicle(input);
                    break;

                case 0:
                    System.out.println("Exiting system... Goodbye!");
                    try {
                        //noinspection BusyWait
                        Thread.sleep(1000);
                    } catch (InterruptedException e) { return; }
                    System.exit(0);

                default:
                    System.out.println("Invalid option... Try again.\n");
            }

            clearScreen();
        }
    }
}
