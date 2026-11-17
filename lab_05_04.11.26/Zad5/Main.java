package Zad5;

public class Main {
    static void main(String[] args) {
        Dog dog = new Dog("Ares");
        Animal animal = dog;

        dog.makeSound();
        dog.paw();
        dog.getName();

        animal.makeSound();
        animal.getName();
        // animal.paw();

        System.out.println(animal.getName());
        dog.setName("Bazyl");
        System.out.println(animal.getName());

        // 1. Dog może wywołać wszystkie metody w klasie Dog oraz wszystkie metody publiczne lub chronione z klasy Animal
        // 2. Przez Animal można wywołać wyłącznie metody w klasie Animal. Nie ma możliwości wywołania metod specyficznych dla klasy Dog
        // 3. Po wywołaniu dog.setName("Bazyl"), animal.getName() również zwróci "Bazyl"
        // 4. Nie. Upcasting nie tworzy nowego obiektu, tylko jedynie nową zmienną referencyjną do bazowego Animal.
    }
}
