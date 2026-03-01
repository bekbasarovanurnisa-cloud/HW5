package org.example.inheritance;

public class EmployeeLast {
    protected String name;
    protected String address;
    protected double salary;
    protected String jobTitle;

    public EmployeeLast(String name, String address, double salary, String jobTitle) {
        this.name = name;
        this.address = address;
        this.salary = salary;
        this.jobTitle = jobTitle;
    }
    public double calculateBonus() {
        return salary * 0.10;
    }


    public void generatePerformanceReport() {
        System.out.println("Performance report for " + name + " (" + jobTitle + ")");
    }


    public void manageProjects() {
        System.out.println(name + " is assigned to projects.");
    }

    public void printInfo() {
        System.out.println(jobTitle + ": " + name + ", " + address + ", Salary: " + salary);
    }
}

