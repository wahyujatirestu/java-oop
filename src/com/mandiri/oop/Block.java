package com.mandiri.oop;

public class Block extends Rectangle{
    private Double height;

    public Block(Double length, Double width, Double height) {
        super(length, width);
        this.height = height;
    }

    @Override
    public Double getRound() {
        return 4 * (length + width + height);
    }

    public Double getVolume(){
        return length * width * height;
    }

    @Override
    public Double getArea() {
        return 2 * ((length * width) + (length * height) + (width * height));
    }
}
