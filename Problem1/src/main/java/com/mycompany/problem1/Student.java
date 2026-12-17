package com.mycompany.problem1;

import java.util.Scanner;

public class Student {
    static Scanner input = new Scanner(System.in);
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

    public void setGrades() {
        for (int i = 0; i < subjects; i++) {
            System.out.print("Enter the grade for subject " + (i + 1) + ": ");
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
    
    public float avgScore(boolean check){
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
    
}