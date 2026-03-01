package org.example.polymorphism;

public class Triangle3 extends Shape3{
    private double base;
    private double height;

    public Triangle3(double base, double height) {
        this.base = base;
        this.height = height;
    }

    public void draw() {
        System.out.println("Drawing a Triangle");
    }
    public double calculateArea() {
        return  (base * height)/2;
    }

}
