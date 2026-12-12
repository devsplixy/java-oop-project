package com.mycompany.problem1;

import java.util.Scanner;

public class Problem1 {
    static Scanner input = new Scanner(System.in);
    static StudentManager manager = new StudentManager();

    public static void addNewStudent() {
        System.out.print("Enter Student ID: ");
        String id = input.nextLine();
        System.out.print("Enter Student Name: ");
        String name = input.nextLine();
        System.out.print("Enter number of subjects: ");
        while (!input.hasNextInt()) {
            System.out.print("Invalid input! Enter an integer: ");
            input.next();
        }
        int subjects = input.nextInt();
        input.nextLine();

        manager.addStudent(id, name, subjects);
    }

    public static void enterGrades() {
        System.out.print("Enter Student ID to add grades: ");
        String id = input.nextLine();
        manager.enterGrades(id);
    }

    public static void calculateAverages() {
        manager.calculateAllAverages();
    }

    public static void displayAll() {
        manager.displayAllStudents();
    }

    public static void searchStudent() {
        System.out.print("Enter Student ID to search: ");
        String id = input.nextLine();
        manager.searchStudent(id);
    }
    
    public static void invalidInput(){
        System.out.println("Invalid input!");
    }
    
    public static void clearScreen() {
        System.out.println("\n#########################################\n");
    }
    public static void main(String[] args) throws InterruptedException {
        while (true) {
            System.out.println("            -----------------------------");
            System.out.println("               Student Grade Management");
            System.out.println("            -----------------------------\n");
            System.out.println("    [1] Add new student             [2] Enter grades for a student");
            System.out.println("    [3] Calculate averages          [4] Display all students");
            System.out.println("    [5] Search for a student by ID  [0] Exit\n");
            System.out.print("Enter your choice: ");

            int choice = input.nextInt();
            input.nextLine(); // for some reason the studentId input gets skipped if this is not present, got it while debugging
            
            clearScreen();
            switch (choice) {
                case 1:
                    addNewStudent();
                    break;
                case 2:
                    enterGrades();
                    break;
                case 3:
                    calculateAverages();
                    break;
                case 4:
                    displayAll();
                    break;
                case 5:
                    searchStudent();
                    break;
                case 0:
                    System.out.println("Exiting program...");
                    Thread.sleep(3000);
                    System.exit(0);
                default:
                    invalidInput();
                    Thread.sleep(3000);
            }
            clearScreen();
        }
    }
}