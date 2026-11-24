package Zad8;

public class Main {
    static void main(String[] args) {
        ReadWrite doc = new TextDocument();

        doc.write("Nam strzelać nie kazano. ");
        doc.write("Wstąpiłem na działo");
        System.out.println(doc.read());

        doc.clear();
        System.out.println("Po czyszczeniu: " + doc.read());
    }
}
