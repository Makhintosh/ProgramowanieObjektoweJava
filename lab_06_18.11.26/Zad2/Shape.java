package Zad2;

public abstract class Shape {
    private String name;
    public abstract double area();

    public Shape(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void printInformation() {
        System.out.println("Figura: " + getName() + " Pole: " + area());
    }
}
