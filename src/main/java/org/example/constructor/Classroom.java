package org.example.constructor;
import java.util.Arrays;

public class Classroom {

    String className;
    String[] students;

    public Classroom(String className, String[] students) {
        this.className = className;
        this.students = students;
    }

    public void info() {

        System.out.println("Class: " + className + ", Students: " + Arrays.toString(students));

    }
}
