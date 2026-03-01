package org.example.polymorphism;

public class Square3 extends Shape3{
    private double side;

    public Square3(double side) {
        this.side = side;
    }

    public void draw() {
        System.out.println("Drawing a Square");
    }
    public double calculateArea() {
        return side * side;
    }

}
