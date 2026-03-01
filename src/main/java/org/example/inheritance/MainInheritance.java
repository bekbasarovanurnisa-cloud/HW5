package org.example.inheritance;

public class MainInheritance {
    static void main(String[] args) {

        //1

//Animal animal = new Animal();
//animal.makeSound();
//
//Cat cat = new Cat();
//cat.makeSound();


        //2
//        Car car = new Car();
//        car.drive();


        //3
//
//        Rectangle rectangle = new Rectangle(5, 3);
//        System.out.println("Area: " + rectangle.getArea());




        //4

//        HRManager manager = new HRManager();
//
//        manager.work();
//        manager.addEmployee();

        //5

//        SavingsAccount account = new SavingsAccount(500);
//
//        account.withdraw(350);
//        System.out.println("Balance: " + account.getBalance());
//
//        account.withdraw(100);
//        System.out.println("Balance: " + account.getBalance());


        //6

//Cheetah cheetah = new Cheetah();
//
//cheetah.move();


        //7

//        Employee2 emp = new Employee2("John", "Timur", "2324", "Software Engineer");
//
//        System.out.println("First Name: " + emp.getFirstName());
//        System.out.println("Last Name: " + emp.getLastName());
//        System.out.println("Employee ID: " + emp.getEmployeeId());


        //8
//
//        Circle circle = new Circle(5);
//
//        System.out.println("Perimeter: " + circle.getPerimeter());
//        System.out.println("Area: " + circle.getArea());


        //9
//        Truck truck = new Truck("Volvo", "FH16", 2020, "Diesel", 10);
//        Car2 car2 = new Car2("Toyota", "Camry", 2022, "Petrol", 4);
//        Motorcycle bike = new Motorcycle("Yamaha", "R1", 2021, "Petrol", true);
//
//        truck.printInfo();
//        System.out.println("Fuel Efficiency: " + truck.calculateFuelEfficiency() + " km/l");
//        System.out.println("Max Speed: " + truck.maxSpeed() + " km/h");
//        System.out.println("Distance in 3 hours at 80 km/h: " + truck.distanceTraveled(3, 80) + " km\n");
//
//        car2.printInfo();
//        System.out.println("Fuel Efficiency: " + car2.calculateFuelEfficiency() + " km/l");
//        System.out.println("Max Speed: " + car2.maxSpeed() + " km/h");
//        System.out.println("Distance in 2 hours at 100 km/h: " + car2.distanceTraveled(2, 100) + " km\n");
//
//        bike.printInfo();
//        System.out.println("Fuel Efficiency: " + bike.calculateFuelEfficiency() + " km/l");
//        System.out.println("Max Speed: " + bike.maxSpeed() + " km/h");
//        System.out.println("Distance in 1.5 hours at 120 km/h: " + bike.distanceTraveled(1.5, 120) + " km\n");



        //10

        Manager manager = new Manager("Alice", "123 Main St", 80000, 5);
        Developer developer = new Developer("Bob", "456 Elm St", 60000, "Java");
        Programmer programmer = new Programmer("Charlie", "789 Oak St", 55000, new String[]{"Python", "C++"});

        // Print info and actions
        manager.printInfo();
        System.out.println("Bonus: " + manager.calculateBonus());
        manager.generatePerformanceReport();
        manager.manageProjects();
        System.out.println();

        developer.printInfo();
        System.out.println("Bonus: " + developer.calculateBonus());
        developer.generatePerformanceReport();
        developer.manageProjects();
        System.out.println();

        programmer.printInfo();
        System.out.println("Bonus: " + programmer.calculateBonus());
        programmer.generatePerformanceReport();
        programmer.manageProjects();
    }


    }
