package com.mandiri.oop;

public class Hero {
    private String name;
    private int damage;
    private int hp;

    public Hero(String name, int damage, int hp) {
        this.name = name;
        this.damage = damage;
        this.hp = hp;
    }

    public void attack(Hero hero){
        hero.hp -= hero.damage;
        System.out.println(this.name + " attacked " + hero.name);
        System.out.println(hero);
    }

    @Override
    public String toString() {
        return "Hero{" +
                "name='" + name + '\'' +
                ", damage=" + damage +
                ", hp=" + hp +
                '}';
    }
}
