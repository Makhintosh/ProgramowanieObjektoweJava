package Zad1;

import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Podaj liczbę całkowitą: ");
        String tekst = scanner.nextLine();

        try {
            int liczba = Integer.parseInt(tekst.trim());
            System.out.println("Podana liczba to: " + liczba);
        } catch (NumberFormatException e) {
            System.out.println("Błąd. Nie podano liczby całkowitej");
        } finally {
            scanner.close();
        }
    }
}