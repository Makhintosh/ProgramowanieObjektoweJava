package Zad10;

public class Main {
    static void identify(Animal animal) {
        System.out.println("Animal");
    }

    static void identify(Dog dog) {
        System.out.println("Dog");
    }

    static void main(String[] args) {
        Animal animal = new Dog();

        identify(animal);
        animal.makeSound();

        // Kompilator wybierze wersję identify (Animal animal)
        // Zostanie wykonana wersja metody z klasy Dog
        // Pierwsze wywołanie kieruje się deklaracją zmiennej, a drugie obiektem, na który ta zmienna wskazuje
    }
}
