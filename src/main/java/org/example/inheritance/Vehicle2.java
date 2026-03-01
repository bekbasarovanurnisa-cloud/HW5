package org.example.inheritance;

public class Vehicle2 {
    protected String make;
    protected String model;
    protected int year;
    protected String fuelType;

    public Vehicle2(String make, String model, int year, String fuelType) {
        this.make = make;
        this.model = model;
        this.year = year;
        this.fuelType = fuelType;
    }


    public double calculateFuelEfficiency() {
        return 0;
    }

    public double distanceTraveled(double hours, double speed) {
        return hours * speed;
    }

    public double maxSpeed() {
        return 0;

    }
        public void printInfo() {
            System.out.println(year + " " + make + " " + model + " (" + fuelType + ")");

        }
}
