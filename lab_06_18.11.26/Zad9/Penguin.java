package Zad9;

public class Penguin extends Bird {
    public Penguin(String name) {
        super(name);
    }

    public void swim() {
        System.out.println(name + " nie umie latać, sadeg");
    }
}
