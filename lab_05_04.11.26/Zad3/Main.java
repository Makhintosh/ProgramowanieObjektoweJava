package Zad3;

public class Main {
    public static void present(Animal animal){
        System.out.println(animal);
        animal.makeSound();
    }

    static void main(String[] args) {
        present(new Dog());
        present(new Cat());
        present(new Cow());

        // Jako że Dog, Cat oraz Cow dziedziczą po Animal, każdy z tych obiektów jest również obiektem typu Animal. Dlatego metoda oczekująca parametru Animal bez problemu przyjmie dowolny obiekt klasy pochodnej.
    }
}
