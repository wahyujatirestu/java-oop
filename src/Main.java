import com.mandiri.oop.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class Main {
    public static void main(String[] args) {
//        HashSet<Integer> numbers = new HashSet<>();
//        numbers.add(1);
//        numbers.add(5);
//        numbers.add(7);
//        numbers.add(15);
//        numbers.add(10);
//        numbers.add(5);

//        HashSet<Rectangle> rectangles = new HashSet<>();
//        rectangles.add(new Rectangle(6.0, 5.0));
//        rectangles.add(new Rectangle(7.0, 5.0));
//        rectangles.add(new Rectangle(8.0, 5.0));
//        rectangles.add(new Rectangle(6.0, 5.0));
//        rectangles.add(new Rectangle(6.0, 5.0));
//
//        for (Rectangle r : rectangles){
//            System.out.println(r);
//        }

//        List<String> trainees = new ArrayList<>();
//        trainees.add("sandy");
//        trainees.add("sanuri");
//        trainees.add("sanpang");
//        trainees.add("andy");
//
//        for (String trainee : trainees){
//            System.out.println(trainee);
//        }
//
//        System.out.println("===============");
//
//        System.out.println(trainees);
//        trainees.add("kiki");
//        System.out.println(trainees);
//
//        System.out.println("=================");
//        trainees.set(2, "Spongebob");
//        System.out.println(trainees);

        Person dania = new Person("Dania");
        Person dana = new Person("Dana");
        Person ania = new Person("Ania");
        Person dani = new Person("Dani");

        dania.addFriend(dana);
        ania.addFriend(dana);
        dana.addFriend(dani);

        ArrayList<Person> mutualAC = dania.getMutualFriends(ania);
        System.out.println("Teman bersama " + dania.getName() + " dan " + ania.getName() + ":");
        for (Person person : mutualAC) {
            System.out.println("- " + person.getName());
        }
    }
}