package org.example.constructor;

public class Car {
    String make;
    String model;
    int year;

    public Car(String make, String model, int year) {
        if (make == null || make.isEmpty()) {
            this.make = "Unknown Make";
        } else {
            this.make = make;
        }


        if (model == null || model.isEmpty()) {
            this.model = "Unknown Model";
        } else {
            this.model = model;
        }


        if (year <= 0) {
            this.year = 2026;
        } else {
            this.year = year;
        }
    }
    }

