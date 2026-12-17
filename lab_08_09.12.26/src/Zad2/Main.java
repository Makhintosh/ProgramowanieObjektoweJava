package Zad2;

public class Main {
    public static int divide(int a, int b) {
        return a / b;
    }

    static void main(String[] args) {
        int a = 10;
        int b = 0;

        try {
            int wynik = divide(a, b);
            System.out.println("Wynik: " + wynik);
        } catch (ArithmeticException e) {
            System.out.println("Nie można dzielić przez 0");
        }

        // Lepiej byłoby od razu sprawdzenie, czy b == 0. Wyjątki służą do łapania nieprzewidzianych sytuacji, a dzielenie przez 0 jest łatywym błędem do wyłapania.
    }
}
