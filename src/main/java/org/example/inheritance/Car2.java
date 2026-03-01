package org.example.inheritance;

public class Car2 extends Vehicle2{
    private int passengers;

    public Car2(String make, String model, int year, String fuelType, int passengers) {
        super(make, model, year, fuelType);
        this.passengers = passengers;
    }
    public double calculateFuelEfficiency() {
        return 15 - (passengers * 0.5);
    }

    public double maxSpeed() {
        return 200;
    }
}
