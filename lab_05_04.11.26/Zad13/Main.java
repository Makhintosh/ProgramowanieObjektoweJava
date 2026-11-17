package Zad13;

public class Main {
    public static void printShape(Shape shape) {
        System.out.println(shape.getName() + " pole: " + shape.area());
    }

    static void main(String[] args) {
        Shape[] shapes = {
                new Circle(5.0),
                new Rectangle(3.0, 4.0),
                new Triangle(6.0, 2.5)
        };

        for (Shape shape : shapes) {
            printShape(shape);
        }
    }
}
