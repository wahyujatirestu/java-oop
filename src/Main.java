import com.mandiri.oop.Car;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Car ayla = new Car( "Ayla", "Yellow", false );
        System.out.println(ayla.print());
        ayla.engineStart();

        ayla.setName("Hyundai");
        System.out.println(ayla.getName());

        Car pajero = new Car();

        System.out.println(pajero.print());
    }
}