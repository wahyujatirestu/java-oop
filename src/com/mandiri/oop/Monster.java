package com.mandiri.oop;

public class Monster implements Hitable{
    private String name;
    private int hp;

    public Monster(String name, int hp) {
        this.name = name;
        this.hp = hp;
    }

    public void getHit(Hero hero){
        this.hp -= hero.getDamage();

    }

    public String getName() {
        return name;
    }

    @Override
    public void receivedDamage(Hero hero) {
        this.hp -= hero.getDamage();
    }

    @Override
    public String toString() {
        return "Monster{" +
                "name='" + name + '\'' +
                ", hp=" + hp +
                '}';
    }

}
