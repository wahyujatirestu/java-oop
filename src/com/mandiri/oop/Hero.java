    package com.mandiri.oop;

    public class Hero implements Hitable {
        private String name;
        private int damage;
        private int hp;
        private int heal;

        public Hero(String name, int damage, int hp) {
            this.name = name;
            this.damage = damage;
            this.hp = hp;
        }

        public Hero(String name, int damage, int hp, int heal) {
            this.name = name;
            this.damage = damage;
            this.hp = hp;
            this.heal = heal;
        }

        public void attack(Hitable hitable){
            hitable.receivedDamage(this);
            System.out.println(this.name + " attacked " + hitable);
            System.out.println(hitable);
        }

        public int getDamage() {
            return damage;
        }

        public void healing(Hero hero){
            if (this.hp <= 0){
                System.out.println(this.name + " Sudah mati. tidak bisa meng-heal");
            } else if (hero.hp <= 0) {
                System.out.println(hero.name + " Sudah mati. tidak bisa di-heal");
            } else if (this.hp <= 3*this.heal) {
                System.out.println(this.name + " HP tidak mencukupi untuk melakukan heal");
            } else {
                this.hp -= this.heal;
                hero.hp += this.heal;
                System.out.println(this.name + " healed " + hero.name + " for " + this.heal + " HP");
            }
        }

        @Override
        public void receivedDamage(Hero hero) {
            this.hp -= hero.damage;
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
