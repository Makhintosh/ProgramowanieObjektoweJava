package Zad11;

public class Car {
    private Engine engine;
    private Gearbox gearbox;

    public Car(Engine engine, Gearbox gearbox) {
        this.engine = engine;
        this.gearbox = gearbox;
    }

    public void start() {
        System.out.println("Uruchomiono samochód");
        engine.ignite();
        gearbox.shiftUp();
    }
}
