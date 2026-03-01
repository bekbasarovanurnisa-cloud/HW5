package org.example.constructor;

public class Student {

    int studentId;
    String studentName;
    int grade;

    public Student(){
        this(23434,"Nisa",5);


    }
    public Student(int studentId,String studentName,int grade){
        this.studentId=studentId;
        this.studentName=studentName;
        this.grade=grade;


    }


}
