package com.mandiri.oop;

public class Jalan {
    private String name;
    private Double jarak;

    public Jalan(String name, Double jarak) {
        this.name = name;
        this.jarak = jarak;
    }

    public String getName() {
        return name;
    }

    public Double getJarak() {
        return jarak;
    }

    @Override
    public String toString() {
        return "Jalan{" +
                "name='" + name + '\'' +
                ", jarak=" + jarak +
                '}';
    }
}
