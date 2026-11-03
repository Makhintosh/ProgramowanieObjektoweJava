package Zad12;

import Zad5.Cat;

public class Main {
    static void main(String[] args) {
        Vehicle pojazd = new Vehicle("Honda", 1999);
        Car samochod = new Car("Audi", 1999, 5);
        Motorcycle motocykl = new Motorcycle("Kawasaki", 2022, 250);
        Truck ciezarowka = new Truck("Volvo", 2023, 25000);

        pojazd.startEngine();
        pojazd.showInformation();
        System.out.println(pojazd.toString());

        samochod.startEngine();
        samochod.showInformation();

        motocykl.startEngine();
        motocykl.showInformation();
        motocykl.showYear();

        ciezarowka.startEngine();
        ciezarowka.showInformation();
    }
}
