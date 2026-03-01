package org.example.inheritance;

public class Manager extends EmployeeLast{


    private int teamSize;

    public Manager(String name, String address, double salary, int teamSize) {
        super(name, address, salary, "Manager");
        this.teamSize = teamSize;
    }


    public double calculateBonus() {
        return salary * 0.20 + teamSize * 100;
    }


    public void generatePerformanceReport() {
        System.out.println(name + " manages a team of " + teamSize + " people. Performance excellent.");
    }


    public void manageProjects() {
        System.out.println(name + " is overseeing multiple projects.");
    }
}


