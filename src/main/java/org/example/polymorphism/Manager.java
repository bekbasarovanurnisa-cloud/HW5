package org.example.polymorphism;

public class Manager extends Employee{

    public Manager(double salary) {
        super(salary);

    }

    public double calculateSalary(){
        return salary;
    }
}
