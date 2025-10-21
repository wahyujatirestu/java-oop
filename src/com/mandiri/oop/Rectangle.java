package com.mandiri.oop;

public class Rectangle {
    protected Double length;
    protected Double width;

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    public double getArea(){
        return length*width;
    }

    public double getRound(){
        return 2*(length + width);
    }

    @Override
    public String toString() {
        return "Rectangle{" +
                "length=" + length +
                ", width=" + width +
                '}';
    }
}
