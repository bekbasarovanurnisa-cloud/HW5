package org.example.polymorphism;

public class Circle3 extends Shape3{

    private double radius;

    public Circle3(double radius) {
        this.radius = radius;
    }
    public void draw() {
        System.out.println("Drawing a Circle");
    }
    public double calculateArea() {
        return Math.PI * radius * radius;
    }


}
