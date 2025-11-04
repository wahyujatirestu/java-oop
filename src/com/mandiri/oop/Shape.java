package com.mandiri.oop;

public abstract class Shape {
////    kita bisa membuat atribute dan constructor
//    protected int length;
//
//    public Shape(int length) {
//        this.length = length;
//    }

//    abstract method
//    wajib di overide oleh class yang mengextends
    abstract public Double getArea();

//    method pada umumnya
//    bisa di override/bisa juga tidak di override(tidak wajib)
    public Double getSesuatu(){
        return 10.0;
    }
}
