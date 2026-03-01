package org.example.inheritance;

public class Motorcycle extends Vehicle2 {
    private boolean sportBike;

    public Motorcycle(String make, String model, int year, String fuelType, boolean sportBike) {
        super(make, model, year, fuelType);
        this.sportBike = sportBike;
    }


    public double calculateFuelEfficiency() {
        return sportBike ? 20 : 25;
    }

    public double maxSpeed() {
        return sportBike ? 250 : 150;
    }
}