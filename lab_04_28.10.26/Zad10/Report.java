package Zad10;

public class Report extends Document{
    @Override
    public Report copy() {
        System.out.println("Kopiowanie raportu");
        return new Report();
    }
}
