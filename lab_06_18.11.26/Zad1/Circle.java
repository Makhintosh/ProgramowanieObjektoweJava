package Zad1;

public class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        super("Kółko");
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }
}
