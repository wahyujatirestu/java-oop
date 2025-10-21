package com.mandiri.oop;

public class Car {
    private String name;
    private String color;
    private int fuel = 0;
    private Boolean isStart = false;

//  constructor


    public Car(String name, String color, Boolean isStart) {
        this.name = name;
        this.color = color;
        this.fuel = 0;
        this.isStart = isStart;
    }

    public void fillFuel(int fuel){
        this.fuel += fuel;
    }

    public void engineStart(){
        if (this.fuel > 0) {
            isStart = true;
            System.out.println("tring tring tirngg");
        } else {
            this.isStart = false;
            System.out.println("insufficient fuel");
        }
    }

    public Car(){

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String print(){
        return "Name: "+ this.name + ", Color: "+ this.color + ", Fuel: "+ this.fuel + ", Is Start: "+ this.isStart;
    }
}
