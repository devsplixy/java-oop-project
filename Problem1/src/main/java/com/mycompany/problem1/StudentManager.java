package com.mycompany.problem1;

import java.util.ArrayList;

public class StudentManager {
    
    private static ArrayList<Student> students = new ArrayList<>();
    
    private static int numberStudents = 0;
    
    public static int getNumberStudents() {
        return numberStudents;
    }
    
    public boolean addStudent(String id) {
        if (searchStudent(id) != null) {
            return false;
        }
        return true;
    }
    public void addStudent(String id, String name, int subjects) {
        if (numberStudents >= 100) {
            System.out.println("\nError: Can't add more students (Limit 100)!");
            try { Thread.sleep(1000); } catch (InterruptedException e) {}
            return;
        }
        students.add(numberStudents, new Student(id, name, subjects));
        numberStudents++;
        System.out.println("\nStudent added successfully!");
    }

    public void enterGrades(String id) {
        Student student = searchStudent(id);
        
        if (searchStudent(id) == null) {
            System.out.println("\nError: Student not found!");
            try { Thread.sleep(1000); } catch (InterruptedException e) {}
            return;
        }
        student.setGrades();
    }

    public void calculateAllAverages() {
        
        if (numberStudents == 0) {
            System.out.println("\nError: No students added yet. Add one!");
            return;
        }
        
        for (int i = 0; i < numberStudents; i++) {
            students.get(i).setAverage(students.get(i).avgScore(true));
        }
        
        System.out.println("\nAverages calculated for all students!");
    }

    public void displayAllStudents() {
        if (numberStudents == 0) {
            System.out.println("\nError: No students to display.");
            try { Thread.sleep(1000); } catch (InterruptedException e) {}
            return;
        }
        System.out.println("--- All Students ---");
        for (int i = 0; i < numberStudents; i++) {
            students.get(i).displayInfo();
            System.out.println("--------------------");
        }
    }

    public Student searchStudent(String id) {
        for (int i = 0; i < numberStudents; i++) {
            if (students.get(i).getStudentID().equals(id)) {
                return students.get(i);
            }
        }
        
        return null;
    }
}