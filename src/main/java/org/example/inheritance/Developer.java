package org.example.inheritance;

public class Developer extends EmployeeLast{

    private String mainLanguage;

    public Developer(String name, String address, double salary, String mainLanguage) {
        super(name, address, salary, "Developer");
        this.mainLanguage = mainLanguage;
    }


    public double calculateBonus() {
        return salary * 0.15;
    }


    public void generatePerformanceReport() {
        System.out.println(name + " writes high-quality code in " + mainLanguage + ".");
    }
    public void manageProjects() {
        System.out.println(name + " is contributing to project development.");
    }


}
