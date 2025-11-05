package com.mandiri.oop;

import java.util.HashMap;

public class ExampleHashmap {
    public static void main(String[] args) {
        HashMap<Integer, String> trainees = new HashMap<>();

        trainees.put(1, "Luffy");
        trainees.put(2, "Jimbey");

        System.out.println(trainees.get(2));
    }

}
