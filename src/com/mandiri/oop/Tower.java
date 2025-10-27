package com.mandiri.oop;

public class Tower implements Hitable{
    private int hp;

    public Tower(int hp) {
        this.hp = hp;
    }

    public void getHit(Hero hero){
        this.hp -= hero.getDamage();
    }

    public int getHp() {
        return hp;
    }

    @Override
    public void receivedDamage(Hero hero) {
        this.hp -= hero.getDamage();
    }

    @Override
    public String toString() {
        return "Tower{" +
                "hp=" + hp +
                '}';
    }

}
