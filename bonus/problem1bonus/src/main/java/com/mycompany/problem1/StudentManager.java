package com.mycompany.problem1;

import java.util.ArrayList;

public class StudentManager {

    private ArrayList<Student> students = new ArrayList<>();

    private static int numberStudents = 0;

    public static int getNumberStudents() {
        return numberStudents;
    }

    public String addStudent(String id, String name, int subjects) {
        if (id == null || id.trim().isEmpty() || name == null || name.trim().isEmpty()) {
            return "Please enter a valid student ID and name.";
        }
        if (subjects < 1) {
            return "Number of subjects must be at least 1.";
        }
        if (numberStudents >= 100) {
            return "Can't add more students (Limit 100)!";
        }
        for (int i = 0; i < numberStudents; i++) {
            if (students.get(i).getStudentID().equals(id)) {
                return "A student with this ID already exists.";
            }
        }
        students.add(numberStudents, new Student(id, name, subjects));
        numberStudents++;
        return "Student added successfully!";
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

    public String enterGrades(String id, float[] grades) {
        for (int i = 0; i < numberStudents; i++) {
            if (students.get(i).getStudentID().equals(id)) {
                if (grades.length != students.get(i).getSubjects()) {
                    return "Please enter exactly " + students.get(i).getSubjects() + " grade(s) for this student.";
                }
                students.get(i).setGrades(grades);
                students.get(i).setAverage(-1);
                return "Grades saved successfully!";
            }
        }
        return "Student not found!";
    }

    public String calculateAllAverages() {

        if (numberStudents == 0) {
            return "No students added yet. Add one!";
        }

        for (int i = 0; i < numberStudents; i++) {
            students.get(i).setAverage(students.get(i).avgScore(true));
        }

        return "Averages calculated for all students!";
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

    public String searchStudentInfo(String id) {
        for (int i = 0; i < numberStudents; i++) {
            if (students.get(i).getStudentID().equals(id)) {
                return "Student Found:\n" + students.get(i).getInfo();
            }
        }
        return "Student not found!";
    }

    public ArrayList<Student> getStudents() {
        return students;
    }
}
