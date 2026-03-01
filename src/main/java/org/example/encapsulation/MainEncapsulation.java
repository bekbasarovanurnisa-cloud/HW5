package org.example.encapsulation;

public class MainEncapsulation {
    static void main(String[] args) {


        //1
//        Person person=new Person("Nisa",18,"Kgz");
//        person.printInfo();
//
//        person.setName("Nurnisa");
//        person.setAge(19);
//        person.setCountry("KZ");
//
//        System.out.println("After Changes:");
//        person.printInfo();



        //2

//        BankAccount bankAccount=new BankAccount(2133213,23.9);
//
//        System.out.println("Account number: "+bankAccount.getAccountNumber());
//        System.out.println("Balance: "+bankAccount.getBalance());
//
//        bankAccount.setAccountNumber(3334);
//        bankAccount.setBalance(30.0);
//
//        System.out.println("after changes: ");
//        System.out.println("Account number: "+bankAccount.getAccountNumber());
//        System.out.println("Balance: "+bankAccount.getBalance());




        //3
//Rectangle rectangle=new Rectangle(22,12);
//        System.out.println("length: "+rectangle.getLength());
//        System.out.println("width: "+rectangle.getWidth());
//
//        rectangle.setLength(33);
//        rectangle.setWidth(21);
//
//        System.out.println("after changes: ");
//
//        System.out.println("length: "+rectangle.getLength());
//        System.out.println("width: "+rectangle.getWidth());




        //4

//Employee employee= new Employee(123435,"Kris",333.0);
//
//employee.Info();
//employee.setEmployee_name("Tom");
//employee.setEmployee_id(223345);
//
//employee.Info();


        //5

//        Circle circle = new Circle(3);
//
//        System.out.println("Radius: " +circle.getRadius());
//
//        circle.setRadius(4);
//        System.out.println(" new radius: " +circle.getRadius());
//
//        System.out.println("Area: " + circle.calculateArea());
//        System.out.println("Perimeter: " + circle.calculatePerimeter());


        //6

//        Car car = new Car("Toyota", "Corolla", 2020, 15000);
//
//        car.info();
//        car.setCompanyName("Honda");
//        car.setModelName("Civic");
//        car.setYear(2022);
//
//        System.out.println("After changes:");
//        car.info();
//


        //7
//Student student = new Student(3232,"Alina");
//        student.info();
//
//
//        student.setStudentName("Bob");
//        student.setStudentId(3443);
//
//
//        student.addGrade(3);
//        student.addGrade(5);
//        student.addGrade(6);
//
//        System.out.println("After changes and adding grades:");
//        student.info();
//



        //8
//
//        Book book = new Book("Harry Potter", "J.K. Rowling", 20.0);
//
//        book.info();
//
//        book.setTitle("Harry Potter and the Philosopher's Stone");
//        book.setAuthor("J.K. Rowling");
//
//        book.applyDiscount(10);
//
//        System.out.println("After changes and discount:");
//        book.info();


        //9

//        Smartphone phone = new Smartphone("Apple", "iPhone 13", 128);
//
//        phone.info();
//
//        phone.setBrand("Samsung");
//        phone.setModel("Galaxy S23");
//
//
//        phone.increaseStorage(64);
//
//        System.out.println("After changes and storage upgrade:");
//        phone.info();


        //10

//        Desktop desktop = new Desktop("Dell", "Intel i5", 8);
//
//        desktop.info();
//
//
//        desktop.setBrand("HP");
//        desktop.setProcesor("AMD Ryzen 7");
//
//
//        desktop.upgradeRam(16);
//
//        System.out.println("After changes and RAM upgrade:");
//        desktop.info();


        //11
//House house= new House("Ankara 1/8",4,120.5);
//        house.info();
//
//        house.setAddress("456 Elm St");
//        house.setNumberOfRooms(5);
//        house.setArea(150.0);
//
//
//        double price = house.calculatePrice(1000);
//        System.out.println("House price: $" + price);



        //12
//                Account account = new Account(12345, "Alice", 500.0);
//
//                account.info();
//
//                account.deposit(200);
//
//                account.withdraw(100);
//
//                account.withdraw(700);
//
//                System.out.println("After transactions:");
//                account.info();


        //13
//        Movie movie = new Movie("Inception", "Christopher Nolan", 148);
//        System.out.println(movie.getMovieDetails());
//
//        movie.setTitle("Interstellar");
//        movie.setDirector("Christopher Nolan");
//        movie.setDuration(169);
//
//        System.out.println("After changes:");
//        System.out.println(movie.getMovieDetails());



        //14

        Product product = new Product("Laptop", "LP123", 1200.0);

        product.info();

        product.applyDiscount(10);

        System.out.println("After applying discount:");
        product.info();
            }


}
