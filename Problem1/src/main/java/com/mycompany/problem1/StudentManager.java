package com.mycompany.problem1;

import java.util.ArrayList;

public class StudentManager {
    
    private ArrayList<Student> students = new ArrayList<>();
    
    private static int numberStudents = 0;
    
    public static int getNumberStudents() {
        return numberStudents;
    }

    public void addStudent(String id, String name, int subjects) {
        if (numberStudents >= 100) {
            System.out.println("Can't add more students (Limit 100)!");
            return;
        }
        students.add(numberStudents, new Student(id, name, subjects));
        numberStudents++;
        System.out.println("Student added successfully!");
    }

    public void enterGrades(String id) {
        for (int i = 0; i < numberStudents; i++) {
            if (students.get(i).getStudentID().equals(id)) {
                students.get(i).setGrades();
                System.out.println("Grades saved successfully!");
                return;
            }
        }
        System.out.println("Student not found!");
    }

    public void calculateAllAverages() {
        
        if (numberStudents == 0) {
            System.out.println("No students added yet. Add one!");
            return;
        }
        
        for (int i = 0; i < numberStudents; i++) {
            students.get(i).setAverage(students.get(i).avgScore(true));
        }
        
        System.out.println("Averages calculated for all students!");
    }

    public void displayAllStudents() {
        if (numberStudents == 0) {
            System.out.println("No students to display.");
            return;
        }
        System.out.println("--- All Students ---");
        for (int i = 0; i < numberStudents; i++) {
            students.get(i).displayInfo();
            System.out.println("--------------------");
        }
    }

    public void searchStudent(String id) {
        for (int i = 0; i < numberStudents; i++) {
            if (students.get(i).getStudentID().equals(id)) {
                System.out.println("Student Found: ");
                students.get(i).displayInfo();
                return;
            }
        }
        System.out.println("Student not found!");
    }
}