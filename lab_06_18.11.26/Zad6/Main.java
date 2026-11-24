package Zad6;

public class Main {
    static void main(String[] args) {
        Printable report = new Report("Tytuł raportu");
        Printable invoice = new Invoice("number");

        report.printHeader();
        report.print();

        invoice.printHeader();
        invoice.print();
    }
}
