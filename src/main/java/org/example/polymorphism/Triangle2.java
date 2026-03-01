package org.example.polymorphism;

public class Triangle2 extends Shape2{
    private double sideA;
    private double sideB;
    private double sideC;
    private double height;

    public Triangle2(double sideA, double sideB, double sideC, double height) {
        this.sideA = sideA;
        this.sideB = sideB;
        this.sideC = sideC;
        this.height = height;
    }

    public double getArea(){
        return (sideA*height)/2 ;
    }
    public  double getPerimeter() {
        return sideA+sideB+sideC;
    }
}
