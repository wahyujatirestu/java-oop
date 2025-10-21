import com.mandiri.oop.Hero;

public class Main {
    public static void main(String[] args) {
        Hero hero1 = new Hero("Layla", 35, 100);
        Hero hero2 = new Hero("Hayabusa", 55, 120);

        System.out.println(hero1);
        System.out.println(hero2);
        hero2.attack(hero1);

    }
}