package Zad6;

public class Main {
    static void main(String[] args) {
        Animal first = new Dog();
        Animal second = new Cat();

        if (first instanceof Dog) {
            Dog myDog = (Dog) first;
            myDog.digHole();
        }

        if (second instanceof Cat myCat) {
            myCat.climb();
        }

        Dog dog = (Dog) second;

        // ClassCastException
    }
}
