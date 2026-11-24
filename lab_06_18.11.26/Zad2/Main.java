package Zad2;

public class Main {
    static void main(String[] args) {
        Shape[] shapes = {
                new Circle(5.0),
                new Rectangle(6.0, 7.0),
                new Triangle(2.1, 3.7)
        };

        for (Shape shape : shapes) {
            shape.printInformation();
        }
    }
}
