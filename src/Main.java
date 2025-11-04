import com.mandiri.oop.*;

public class Main {
    public static void main(String[] args) {
//        Rectangle rectangle = new Rectangle(8.0, 4.0);
//        System.out.println(rectangle);
//        System.out.println(rectangle.getArea());
//        System.out.println(rectangle.getRound());
//
//        Circle circle = new Circle(7.0);
//        System.out.println(circle.getArea());
//
//        Triangle triangle = new Triangle(3.0, 5.0);
//        Triangle triangle2 = new Triangle(6.0, 8.0);
//        System.out.println(triangle.getArea());
//
//        ShapeCalculator shapeCalculator = new ShapeCalculator();
//        shapeCalculator.addShape(triangle);
//        shapeCalculator.addShape(triangle2);
//        shapeCalculator.addShape(rectangle);
//        shapeCalculator.addShape(circle);
//        System.out.println("Total area = " + shapeCalculator.getTotalArea());

//        Shape[] shapes = {triangle2, triangle, circle, rectangle};
//        shapeCalculator.getTotalArea(shapes);

//        casting
//        Shape shape = new Circle(5.0);
//        Block block = (Block) new Rectangle(5.0, 7.0);
//        System.out.println(block);
        Circle circle1 = new Circle(5.0);
        Circle circle2 = new Circle(5.0);
        System.out.println(circle1);
        System.out.println(circle2);

        Rectangle rectangle = new Rectangle(5.0, 8.0);
        Rectangle rectangle2 = new Rectangle(5.0, 8.0);
//        equaal == compare
        System.out.println(circle1.equals(circle2));
        System.out.println(rectangle.equals(rectangle2));
    }
}