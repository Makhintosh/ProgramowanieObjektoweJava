package Zad1;

public class Main {
    static void main(String[] args) {
        Animal first = new Dog();
        Animal second = new Cat();

        first.makeSound();
        second.makeSound();

        // 1. Typem referencji jest Animal
        // 2. Rzeczywistym typem obiektu jest Dog
        // 3. Zostanie wykonana wersja z klasy Dog oraz Cat
        // 4. Nie, kompilator patrzy na typ referencji, jeżeli w klasie dziedziczącej występuje metoda, która nie jest w klasie dziedzicznej to kompilator jej nie widzi.
    }
}
