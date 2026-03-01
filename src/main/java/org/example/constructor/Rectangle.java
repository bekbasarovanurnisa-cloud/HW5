package org.example.constructor;

public class Rectangle {

    int length;
    int width;

    public Rectangle(int length, int width) {
        this.length = length;
        this.width = width;


    }
    public Rectangle(Rectangle copy){
        this.length=copy.length;
        this.width=copy.width;

    }
}
