package org.example.encapsulation;

public class Car {

    private String companyName;
    private String modelName;
    private int year;
    private int mileage;

    public Car(String companyName, String modelName, int year, int mileage) {
        this.companyName = companyName;
        this.modelName = modelName;
        this.year = year;
        this.mileage = mileage;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getModelName() {
        return modelName;
    }

    public void setModelName(String modelName) {
        this.modelName = modelName;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }


    public int getMileage() {
        return mileage;
    }

    public void info() {
        System.out.println("Company: " + getCompanyName());
        System.out.println("Model: " + getModelName());
        System.out.println("Year: " + getYear());
        System.out.println("Mileage: " + getMileage() + " km");

    }
}