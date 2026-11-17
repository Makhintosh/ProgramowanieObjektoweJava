package Zad5;

public class Dog extends Animal {
    public Dog(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println("Hau");
    }

    public void paw() {
        System.out.println(getName() + " podaje łape");
    }
}
