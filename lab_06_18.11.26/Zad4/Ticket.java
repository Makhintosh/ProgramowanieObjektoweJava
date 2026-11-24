package Zad4;

public class Ticket implements Printable {
    private String eventName;
    private String seat;

    public Ticket(String eventName, String seat) {
        this.eventName = eventName;
        this.seat = seat;
    }

    @Override
    public void print() {
        System.out.println("Bilet na: " + eventName + " Miejsce: " + seat);
    }
}
