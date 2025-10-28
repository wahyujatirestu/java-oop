package com.mandiri.oop;

public class Motor implements Kendaraan{
    private String name;
    private double bensin;

    public Motor(String name, double bensinAwal) {
        this.name = name;
        this.bensin = bensinAwal;
    }

    @Override
    public String toString() {
        return "Motor{" +
                "name='" + name + '\'' +
                ", bensin=" + bensin +
                '}';
    }

    @Override
    public void isiBensin(double liter) {
        bensin += liter;
        System.out.println("Motor " + name + " diisi bensin sebanyak " + liter + " liter. Total bensin: " + bensin);
    }

    @Override
    public void bergerak(Jalan jalan) {
        double jarak = jalan.getJarak();
        double bensinDiperlukan = jarak * 0.5;

        System.out.println("\nMotor " + name + " melaju di jalan " + jalan.getName() + " sejauh " + jarak + " km.");

        if (bensin >= bensinDiperlukan){
            bensin -= bensinDiperlukan;
            System.out.println("Perjalanan selesai. Sisa bensin " + bensin + " liter");
        } else {
            double jarakDitempuh = bensin / 0.5;
            double sisaJarak = jarak - jarakDitempuh;
            bensin = 0;

            System.out.println("Bensin telah habis! masih tersisa jarak " + sisaJarak + "km yang belum ditempuh");
        }
    }
}
