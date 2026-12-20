package com.mycompany.problem1;

import java.util.Scanner;

public class Problem1 {
    static Scanner input = new Scanner(System.in);
    static StudentManager manager = new StudentManager();

    public static void addNewStudent() {
        System.out.print("Enter Student ID: ");
        String id = input.nextLine();
        
        if (!manager.addStudent(id)) {
            System.out.println("\nERROR: Student already added!");
            try { Thread.sleep(1000); } catch (InterruptedException e) {}
            return;
        }
        
        System.out.print("Enter Student Name: ");
        String name = input.nextLine();
        System.out.print("Enter number of subjects: ");
        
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
        Student student = manager.searchStudent(id);
        
        if (student != null) {
            System.out.println("Student found: ");
            student.displayInfo();
        } else {
            System.out.println("\nERROR: Student not found!");
        }
        
    }
    
    public static void invalidInput(){
        System.out.println("\n1ERROR: Invalid option... Try again!");
    }
    
    public static void clearScreen() {
        System.out.println("\n=====================================================\n");
    }
    public static void main(String[] args) {
        while (true) {
            System.out.println("            -----------------------------");
            System.out.println("               Student Grade Management");
            System.out.println("            -----------------------------\n");
            System.out.println("    [1] Add new student             [2] Enter grades for a student");
            System.out.println("    [3] Calculate averages          [4] Display all students");
            System.out.println("    [5] Search for a student by ID  [0] Exit");
            System.out.print("\nEnter your choice: ");

            int choice = input.nextInt();
            input.nextLine();
            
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
                    try { Thread.sleep(1000); } catch (InterruptedException e) {}
                    System.exit(0);
                default:
                    invalidInput();
                    try { Thread.sleep(1000); } catch (InterruptedException e) {}
            }
            clearScreen();
        }
        
    }
}