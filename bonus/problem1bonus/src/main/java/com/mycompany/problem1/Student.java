package com.mycompany.problem1;

import java.util.Scanner;

public class Student {
    private String studentID;
    private String name;
    private int subjects;
    private float[] grades;
    private float average;

    public Student(String studentID, String name, int subjects) {
        this.studentID = studentID;
        this.name = name;
        this.subjects = subjects;
        this.grades = new float[subjects];

        for (int i = 0; i < subjects; i++) {
            this.grades[i] = -1;
        }

        this.average = -1;
    }

    public String getStudentID() {
        return studentID;
    }

    public String getName() {
        return name;
    }

    public int getSubjects() {
        return subjects;
    }

    public void setGrades(float[] newGrades) {
        for (int i = 0; i < subjects && i < newGrades.length; i++) {
            grades[i] = newGrades[i];
        }
    }

    // Kept for console compatibility (original method)
    public void setGrades() {
        Scanner input = new Scanner(System.in);
        for (int i = 0; i < subjects; i++) {
            System.out.print("Enter the grade for subject " + (i + 1) + ": ");
            while (!input.hasNextFloat()) {
                System.out.print("Invalid input! Enter a number: ");
                input.next();
            }
            grades[i] = input.nextFloat();
        }
    }

    public float avgScore() {

        if (average != -1)
            return average;

        int counter = 0;
        float sum = 0;

        for (float grade : grades) {
            if (grade != -1) {
                sum += grade;
                counter++;
            }
        }

        if (counter == 0) {
            return 0;
        }
        return sum / counter;
    }

    public float avgScore(boolean check) {
        int counter = 0;
        float sum = 0;

        for (float grade : grades) {
            if (grade != -1) {
                sum += grade;
                counter++;
            }
        }

        if (counter == 0) {
            return 0;
        }
        return sum / counter;
    }

    public char getLetterGrade() {
        switch ((int) avgScore() / 10) {
            case 10:
            case 9:
                return 'A';
            case 8:
                return 'B';
            case 7:
                return 'C';
            case 6:
            case 5:
                return 'D';
            default:
                return 'F';
        }
    }

    public void setAverage(float average) {
        this.average = average;
    }

    public void displayInfo() {
        System.out.println("ID: " + studentID + "\nName: " + name + "\nAverage: " + avgScore() + "\nLetter Grade: " + getLetterGrade());
    }

    public String getInfo() {
        return "ID: " + studentID + "\nName: " + name + "\nAverage: " + avgScore() + "\nLetter Grade: " + getLetterGrade();
    }
}
