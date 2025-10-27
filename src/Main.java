import com.mandiri.oop.Hero;
import com.mandiri.oop.Monster;
import com.mandiri.oop.Tower;

public class Main {
    public static void main(String[] args) {
        Hero hero1 = new Hero("Layla", 35, 100);
        Hero hero2 = new Hero("Hayabusa", 55, 120);
        Hero rafaela = new Hero("Rafaela", 20, 100, 5);
        Monster gorgon = new Monster("Gorgon", 300);
        Tower tower = new Tower(600);

        System.out.println(hero1);
        System.out.println(hero2);
        hero2.attack(hero1);
        hero2.attack(gorgon);
        hero2.attack(tower);
        rafaela.healing(hero1);
        System.out.println(hero1);
        System.out.println(rafaela);
        System.out.println(gorgon);
        System.out.println(tower);


    }
}