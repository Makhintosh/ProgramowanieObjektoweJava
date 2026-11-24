package Zad5;

public class Main {
    static void main(String[] args) {
        Report report = new Report("Nazwa", ":)");

        Printable printable = report;
        Exportable exportable = report;
        Savable savable = report;

        printable.print();
        //printable.exportToPdf(); //nie dziala

        exportable.exportToPdf();

        savable.saveToFile("MyLittlePony.txt");
    }
}
