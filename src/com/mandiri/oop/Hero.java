    package com.mandiri.oop;

    public class Hero {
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

        public void attack(Hero hero){
            hero.hp -= this.damage;
            System.out.println(this.name + " attacked " + hero.name);
            System.out.println(hero);
        }

        public void attack(Monster monster){
            monster.getHit(this);
            System.out.println(this.name + " attacked " + monster.getName());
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
        public String toString() {
            return "Hero{" +
                    "name='" + name + '\'' +
                    ", damage=" + damage +
                    ", hp=" + hp +
                    '}';
        }
    }
