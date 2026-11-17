package Zad2;

public class Main {
    static void main(String[] args) {
        Animal[] animals = {
                new Dog(),
                new Cat(),
                new Cow(),
                new Sheep()
        };

        for (Animal animal : animals){
            animal.makeSound();
        }
    }
}
