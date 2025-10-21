package com.mandiri.oop;

public class Block extends Rectangle{
    private Double height;

    public Block(double length, double width, Double height) {
        super(length, width);
        this.height = height;
    }

    @Override
    public double getRound() {
        return 4 * (length + width + height);
    }

    public double getVolume(){
        return length * width * height;
    }

    @Override
    public double getArea() {
        return 2 * ((length * width) + (length * height) + (width * height));
    }
}
