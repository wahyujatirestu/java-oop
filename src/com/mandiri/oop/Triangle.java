package com.mandiri.oop;

public class Triangle extends Shape{
    protected Double base;
    protected Double height;

    public Triangle(Double base, Double height){
        this.base = base;
        this.height = height;
    }

    @Override
    public Double getArea() {
        return  (base * height) / 2;
    }

    @Override
    public String toString() {
        return "Triangle{" +
                "base=" + base +
                ", height=" + height +
                '}';
    }
}
