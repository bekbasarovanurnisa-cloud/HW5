package org.example.constructor;

import java.util.Arrays;

public class MainConstructor {
    static void main(String[] args) {

        //1
//        Cat obj = new Cat();
//        System.out.println(obj.getName()+" "+"\n"+obj.getAge());
//
//        //2
//        Dog dog = new Dog("Shar",3);
//        System.out.println("Age: "+dog.age+" "+"\n"+"Name: "+ dog.name);
//
//        //3
//
//        Book book = new Book("sun","Pushkin");
//        book.info();
//
//        Book book1=new Book("lev","Noname",33);
//        book1.info();
//
//        Book book2= new Book();
//        System.out.println(book2.getTitle()+" "+book2.getAuthor()+" "+book2.getPrice());
//

        //4

//        Student student = new Student();
//        System.out.println(student.studentId+" "+student.studentName+" "+student.grade);
//
//        Student student1= new Student(666,"jjj",4);
//        System.out.println(student1.studentId+" "+student1.studentName+" "+student1.grade);


        //5

//        Rectangle rectangle= new Rectangle(32,12);
//        Rectangle rectangle1= new Rectangle(rectangle);
//        System.out.println("Rectangle 1: " + rectangle.length + " x " + rectangle.width);
//        System.out.println("Rectangle 2: " + rectangle1.length + " x " + rectangle1.width);



        //6

//Account account= new Account("",-4.0);
//account.info();


        //7
//        Car car = new Car("BMW","camry",2026);
//        System.out.println(car.make+" "+car.model+" "+car.year);
//
//     Car car1=new Car(null,"",0);
//        System.out.println(car1.make+" "+car1.model+" "+car1.year);



        //9
        String[] list = {"Nisa", "Katya", "Dmitry"};

        Classroom classroom=new Classroom("10-a",list);
        classroom.info();
    }
}
