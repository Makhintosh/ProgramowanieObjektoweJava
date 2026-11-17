package Zad7;

public class Main {
    public static void specialAction(Animal animal) {
        if (animal instanceof Dog dog) {
            dog.digHole();
        } else if (animal instanceof Cat cat) {
            cat.climb();
        } else {
            System.out.println("Brak specialnej akcji");
        }
    }

    static void main(String[] args) {
        Animal[] animals = {new Dog(), new Cat(), new Cow()};

        for (Animal animal : animals) {
            specialAction(animal);
        }
    }
}
