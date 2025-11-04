package com.mandiri.oop;

import java.util.ArrayList;
import java.util.Objects;

public class Person {
    private String name;
    private ArrayList<Person> friends;

    public Person(String name) {
        this.name = name;
        this.friends = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void addFriend(Person p) {
        if (!friends.contains(p) && p != this){
            friends.add(p);
            p.friends.add(this);
        }
    }

    public ArrayList<Person> getFriends() {
        return friends;
    }

    public ArrayList<Person> getMutualFriends(Person other){
        ArrayList<Person> mutuals = new ArrayList<>();
        for (Person f : this.friends){
            if (other.getFriends().contains(f)) {
                mutuals.add(f);
            }
        }

        return mutuals;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return Objects.equals(name, person.name) && Objects.equals(friends, person.friends);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, friends);
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                '}';
    }
}
