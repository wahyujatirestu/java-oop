import com.mandiri.oop.Block;
import com.mandiri.oop.Rectangle;

public class Main {
    public static void main(String[] args) {
        Rectangle rectangle = new Rectangle(8.0, 4.0);
        System.out.println(rectangle);
        System.out.println(rectangle.getArea());
        System.out.println(rectangle.getRound());

        Block block = new Block(8.0, 4.0, 2.0);
        System.out.println(block.getArea());
        System.out.println(block.getRound());
        System.out.println(block.getVolume());
    }
}