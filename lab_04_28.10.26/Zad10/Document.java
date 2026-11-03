package Zad10;

public class Document {
    public Document copy(){
        System.out.println("Kopiowanie dokumentu");
        return new Document();
    }
}
