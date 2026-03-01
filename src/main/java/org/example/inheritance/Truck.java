package org.example.inheritance;

public class Truck extends Vehicle2 {

    private double loadCapacity;

    public Truck(String make, String model, int year, String fuelType, double loadCapacity) {
        super(make, model, year, fuelType);
        this.loadCapacity = loadCapacity;
    }
    public double calculateFuelEfficiency() {
        return 5 - (loadCapacity * 0.5);
    }

    public double maxSpeed() {
        return 120;

    }
}
