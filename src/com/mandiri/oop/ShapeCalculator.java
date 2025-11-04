package com.mandiri.oop;

import java.util.ArrayList;
import java.util.List;

public class ShapeCalculator {
//    private List<Shape> shapes = new ArrayList<>();
//
//    public void addShape(Shape shape){
//        shapes.add(shape);
//    }
//
//    public Double getTotalArea(){
//        Double total = 0.0;
//        for (Shape shape : shapes){
//            total += shape.getArea();
//        }
//
//        return total;
//    }
    public void getTotalArea(Shape[] shapes){
        Double total = 0.0;

        for (Shape shape : shapes){
            total+=shape.getArea();
        }

        System.out.println(total);
    }

}
