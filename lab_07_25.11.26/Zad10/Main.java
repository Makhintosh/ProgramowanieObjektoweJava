package Zad10;

public class Main {
    static void main(String[] args) {
        Validator first = new NotBlankValidator();
        Validator second = new NotBlankValidator();

        System.out.println(first.isValid("Igor"));
        System.out.println(second.isValid(" "));

        // Klasa anonimowa powinna być jednorazowa. Jeżeli chcemy używać tej klasy ponownie to lepiej zrobić zwykłą klasę
    }
}
