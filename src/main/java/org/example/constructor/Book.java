package org.example.constructor;

public class Book {

   private String title;
    private String author;
    private double price;


    public Book(){
        this.title="unknown";
        this.author="unknown";
        this.price=0;

    }
    public Book(String title,String author){
        this.author=author;
        this.title=title;
    }


    public  Book(String title,String author,double price){
        this.author=author;
        this.title=title;
        this.price=price;
    }
    public String getAuthor(){
        return author;
    }
    public  double getPrice(){
        return price;
    }
    public String getTitle(){
        return title;
    }
    public void info(){
        System.out.println(title+" "+ author+" "+price);
    }
}
