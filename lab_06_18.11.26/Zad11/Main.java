package Zad11;

public class Main {
    static void main(String[] args) {
        Engine engine = new Engine("1.6 Benzyna");
        Gearbox gearbox = new Gearbox("Volkswagen");
        Car car = new Car(engine, gearbox);

        car.start();

        // Dziedziczenie oznacza, że klasa jest rodzajem klasy bazowej (IS-A). Silnik nie jest rodzajem samochodu
    }
}
