package org.example.encapsulation;

import java.util.ArrayList;


public class Student {

    private int studentId;
    private String  studentName;
    private ArrayList<Double>grades;

    public Student(int studentId, String studentName) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.grades = new ArrayList<>();
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public void addGrade(double grade){
        if (grade >= 1 && grade <= 5) {
            grades.add(grade);
        } else {
            System.out.println("Invalid grade "+grade+"! Must be between 1 and 5");
        }
    }


    public ArrayList<Double> getGrades() {
        return grades;
    }

    public void info() {
        System.out.println("Student ID: " + getStudentId());
        System.out.println("Student Name: " + getStudentName());
        System.out.println("Grades: " + getGrades());
    }
}

