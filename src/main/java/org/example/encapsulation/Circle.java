package org.example.encapsulation;



public class Circle {

    private int radius;

    public Circle(int radius) {
        this.radius = radius;
    }

    public int getRadius() {
        return radius;
    }

    public void setRadius(int radius) {
        this.radius = radius;
    }

   public double calculateArea(){
       return Math.PI*Math.pow(getRadius(),2);
    }

    public double calculatePerimeter(){
      return  2*Math.PI*getRadius();
    }
}
