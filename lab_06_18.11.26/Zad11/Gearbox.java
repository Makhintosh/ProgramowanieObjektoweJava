package Zad11;

public class Gearbox {
    private String producer;

    public Gearbox(String producer) {
        this.producer = producer;
    }

    public void shiftUp() {
        System.out.println("Wrzucono wyższy bieg");
    }
}
