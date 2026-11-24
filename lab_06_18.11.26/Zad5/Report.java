package Zad5;

public class Report implements Printable, Exportable, Savable {
    private String title;
    private String content;

    public Report(String title, String content) {
        this.title = title;
        this.content = content;
    }

    @Override
    public void print() {
        System.out.println("Drukowanie");
    }

    @Override
    public void exportToPdf() {
        System.out.println("Eksportowanie");
    }

    @Override
    public void saveToFile(String fileName) {
        System.out.println("Zapisywanie");
    }
}
