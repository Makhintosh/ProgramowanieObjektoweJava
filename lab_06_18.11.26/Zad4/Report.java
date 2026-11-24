package Zad4;

public class Report implements Printable {
    private String title;
    private String author;

    public Report(String title, String author) {
        this.title = title;
        this.author = author;
    }

    @Override
    public void print() {
        System.out.println("Raport: " + title + " Autorstwa: " + author);
    }
}
