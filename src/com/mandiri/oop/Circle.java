package com.mandiri.oop;

public class Circle extends Shape {

//    protected Double phi;
//    protected Double r;
//
//    public Circle(Double phi, Double r) {
//        this.phi = phi;
//        this.r = r;
//    }
//    @Override
//    public Double getArea() {
//        return phi * r * r;
//    }

    protected Double radius;

    public Circle(Double radius){
        this.radius = radius;
    }

    @Override
    public Double getArea(){
        return Math.PI * Math.pow(radius, 2);
    }

    @Override
    public String toString() {
        return "Circle{" +
                "radius=" + radius +
                '}';
    }
}
