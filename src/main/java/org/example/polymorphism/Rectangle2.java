package org.example.polymorphism;

public class Rectangle2 extends Shape2 {
    private int length;
    private int width;

    public Rectangle2(int width, int length) {
        this.width = width;
        this.length = length;
    }
    public double getArea(){
        return length*width;
    }
    public  double getPerimeter() {
        return 2*(length+width);
    }
}
