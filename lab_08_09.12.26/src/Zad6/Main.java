package Zad6;

public class Main {
    static void main(String[] args) {
        try {
            int liczba = Integer.parseInt("abc");
            System.out.println("Liczba: " + liczba);
        } catch (NumberFormatException e) {
            System.out.println("Błąd formatu liczby: " + e.getMessage());
        } catch (RuntimeException e) {
            System.out.println("Błąd czasu wykonania: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Inny, ogólny wyjątek: " + e.getMessage());
        }

        // Exception e odbiera każdy możliwy wyjątek.
    }
}
