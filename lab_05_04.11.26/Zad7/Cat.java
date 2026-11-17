package Zad7;

public class Cat extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Miał");
    }

    public void climb() {
        System.out.println("Kot wchodzi po drzewie");
    }
}
