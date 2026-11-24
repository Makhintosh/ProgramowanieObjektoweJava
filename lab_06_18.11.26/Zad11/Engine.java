package Zad11;

public class Engine {
    private String type;

    public Engine(String type) {
        this.type = type;
    }

    public void ignite() {
        System.out.println("Silnik: " + type + " został uruchomiony.");
    }
}
