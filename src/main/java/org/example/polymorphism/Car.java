package org.example.polymorphism;

public class Car extends Vehicle{
    public void speedUp(){
        speed+=20;
        System.out.println("Car speed: "+ speed);
    }
}
