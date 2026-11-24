package Zad6;

public class Invoice implements Printable {
    private String invoiceNumber;

    public Invoice(String invoiceNumber) {
        this.invoiceNumber = invoiceNumber;
    }

    @Override
    public void printHeader() {
        System.out.println("Nagłowek faktury");
    }

    @Override
    public void print() {
        System.out.println("Faktura");
    }
}
