package org.example.inheritance;

public class Programmer extends EmployeeLast{

    private String[] programmingLanguages;

    public Programmer(String name, String address, double salary, String[] programmingLanguages) {
        super(name, address, salary, "Programmer");
        this.programmingLanguages = programmingLanguages;
    }


    public double calculateBonus() {
        return salary * 0.12;
    }

    public void generatePerformanceReport() {
        System.out.print(name + " programs in: ");
        for (String lang : programmingLanguages) {
            System.out.print(lang + " ");
        }
        System.out.println();
    }
    public void manageProjects() {
        System.out.println(name + " is coding assigned project modules.");
    }
}

