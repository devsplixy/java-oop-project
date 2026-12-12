package com.mycompany.problem1;

public class StudentManager {
    private Student[] students = new Student[100];
    private static int numberStudents = 0;

    public static int getNumberStudents() {
        return numberStudents;
    }

    public void addStudent(String id, String name, int subjects) {
        if (numberStudents >= students.length) {
            System.out.println("Can't add more students (Limit 100)!");
            return;
        }
        students[numberStudents] = new Student(id, name, subjects);
        numberStudents++;
        System.out.println("Student added successfully!");
    }

    public void enterGrades(String id) {
        for (int i = 0; i < numberStudents; i++) {
            if (students[i].getStudentID().equals(id)) {
                students[i].setGrades();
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
            students[i].avgScore();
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
            students[i].displayInfo();
            System.out.println("--------------------");
        }
    }

    public void searchStudent(String id) {
        for (int i = 0; i < numberStudents; i++) {
            if (students[i].getStudentID().equals(id)) {
                System.out.println("Student Found:");
                students[i].displayInfo();
                return;
            }
        }
        System.out.println("Student not found!");
    }
}