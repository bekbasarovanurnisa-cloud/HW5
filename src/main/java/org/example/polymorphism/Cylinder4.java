package org.example.polymorphism;

public class Cylinder4 extends Shape4 {
    private double radius;
    private double height;

    public Cylinder4(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }

    public void draw() {
        System.out.println("Drawing a Cylinder");
    }

    public double calculateArea() {
        return 2 * Math.PI * radius * (radius + height);
    }
}