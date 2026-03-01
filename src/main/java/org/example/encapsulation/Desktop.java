package org.example.encapsulation;

public class Desktop {
    private String brand ;
    private String procesor;
    private int ramSize;


    public Desktop(String brand, String procesor, int ramSize) {
        this.brand = brand;
        this.procesor = procesor;
        this.ramSize = ramSize;

    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getProcesor() {
        return procesor;
    }

    public void setProcesor(String procesor) {
        this.procesor = procesor;
    }

    public int getRamSize() {
        return ramSize;
    }

    public void setRamSize(int ramSize) {
        this.ramSize = ramSize;
    }
    public void upgradeRam(int value){
        if (value > 0) {
            ramSize += value;
        } else {
            System.out.println("Invalid value! Must be positive.");
        }
    }
    public void info() {
        System.out.println("Brand: " + getBrand());
        System.out.println("Processor: " + getProcesor());
        System.out.println("RAM: " + getRamSize() + " GB");

    }
}
