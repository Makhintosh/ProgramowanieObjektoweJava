package Zad8;

public class Main {
    public static void methodA() {
        try {
            methodB();
        } catch (DataProcessingException e) {
            System.out.println("Obsłużono wyjątek w methodA: " + e.getMessage());
        }

        System.out.println("Koniec methodA");
    }

    public static void methodB() {
        System.out.println("Start methodB");
        methodC();
        System.out.println("Koniec methodB");
    }

    public static void methodC() {
        System.out.println("Start methodC");
        throw new DataProcessingException("Błąd podczas przetwarzania danych w methodC");
    }

    static void main(String[] args) {
        methodA();
        System.out.println("Program się zakończył");
    }

    // Jeżeli nie obsłużymy wyjątku to JVM wywali błąd
    // Czyta się go od góry do dołu
    // Wyjątek przerwie methodC i methodB, ale zostanie przechwycony przez catch w methodA
}
