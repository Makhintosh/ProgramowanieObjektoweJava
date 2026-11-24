package Zad4;

public class Main {
    static void main(String[] args) {
        Printable[] elements = new Printable[]{
                new Invoice("jakistamnumer", 67000),
                new Report("Czy wyciskanie na klatę lodówką jest optymalne? ", "wojfer87"),
                new Ticket("Liga mistrzów", "34B")
        };

        for (Printable element : elements) {
            element.print();
        }
    }
}
