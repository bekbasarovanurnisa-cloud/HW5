package org.example.encapsulation;

public class Product {
    private String productName;
    private String productCode;
    private double price;

    public Product(String productName, String productCode, double price) {
        this.productName = productName;
        this.productCode = productCode;
        this.price = price;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
    public void applyDiscount(double percentage){
            price = price - (price * percentage / 100);

    }

    public void info() {
        System.out.println("Product Name: " + getProductName());
        System.out.println("Product Code: " + getProductCode());
        System.out.println("Price: $" + getPrice());

    }

}
