package org.example.polymorphism;

public class MainPoly {
    static void main(String[] args) {



        //1
//        AnimalFamily animal1 = new Bird();
//        AnimalFamily animal2 = new Cat();
//
//        animal1.sound();
//        animal2.sound();


        //2

//        Vehicle vehicle = new Car();
//        Vehicle vehicle1= new Bycicle();
//
//        vehicle.speedUp();
//        vehicle1.speedUp();


        //3

//        Shape s1 = new Circle(5);
//        Shape s2 = new Rectangle(4, 6);
//        Shape s3 = new Triangle(3, 8);
//
//        System.out.println("Circle area: " + s1.calculateArea());
//        System.out.println("Rectangle area: " + s2.calculateArea());
//        System.out.println("Triangle area: " + s3.calculateArea());


        //4

//        Employee employee=new Manager(23333);
//        Employee employee1=new Programmer(244556);
//
//        System.out.println("Manager salary "+employee.calculateSalary());
//        System.out.println("Programmer salary "+employee1.calculateSalary());


        //5

//        Sports sports= new Footbal();
//        Sports sports1= new Basketball();
//        Sports sports2= new Rugby();
//
//        sports.play();
//        sports1.play();
//        sports2.play();

        //6
//Shape2 circle2= new Circle2(4);
//Shape2 rectangle2=new Rectangle2(2,4);
//Shape2 triangle2=new Triangle2(3,4,5,4);
//
//        System.out.println("Circle area: " + circle2.getArea());
//        System.out.println("Circle perimeter: " + circle2.getPerimeter());
//
//        System.out.println("Rectangle area: " + rectangle2.getArea());
//        System.out.println("Rectangle perimeter: " + rectangle2.getPerimeter());
//
//        System.out.println("Triangle area: " + triangle2.getArea());
//        System.out.println("Triangle perimeter: " + triangle2.getPerimeter());



        //7

//        Animal bird2 = new Bird2();
//        Animal panthera = new Panthera();
//
//        bird2.move();
//        bird2.makeSound();
//
//        panthera.move();
//        panthera.makeSound();


        //8
//        Shape3 circle3 = new Circle3(5);
//        Shape3 square3 = new Square3(4);
//        Shape3 triangle3 = new Triangle3(3, 6);
//
//        circle3.draw();
//        System.out.println("Circle area: " + circle3.calculateArea());
//
//        square3.draw();
//        System.out.println("Square area: " + square3.calculateArea());
//
//        triangle3.draw();
//        System.out.println("Triangle area: " + triangle3.calculateArea());


        //9

//        BankAccount savings = new SavingsAccount(500);
//        BankAccount checking = new CheckingAccount(500);
//
//        System.out.println("Savings Account");
//        savings.deposit(200);
//        savings.withdraw(550);
//        savings.withdraw(400);
//
//        System.out.println(" Checking Account");
//        checking.deposit(300);
//        checking.withdraw(750);
//        checking.withdraw(100);
//


        //10

//Animal3 lion = new Lion();
//Animal3 tiger = new Tiger();
//Animal3 panther = new Panther();
//
//
//lion.eat();
//lion.sound();
//
//tiger.eat();
//tiger.sound();
//
//panther.eat();
//panther.sound();

        //11

//        Vehicle2 car = new Car2();
//        Vehicle2 motorcycle= new Motorcycle();
//
//        car.startEngine();
//        car.stopEngine();
//        motorcycle.startEngine();
//        motorcycle.stopEngine();


        //12

        Shape4 circle = new Circle4(5);
        Shape4 cylinder = new Cylinder4(3, 7);

        circle.draw();
        System.out.println("Circle area: " + circle.calculateArea());

        cylinder.draw();
        System.out.println("Cylinder total surface area: " + cylinder.calculateArea());
    }
}