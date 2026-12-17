package Zad9;

public class Main {
    static void main(String[] args) {
        System.out.println("1. Bez wyjątku");
        try {
            System.out.println("try");
        } catch (Exception e) {
            System.out.println("catch");
        } finally {
            System.out.println("finally");
        }

        System.out.println("");
        System.out.println("2. Z wyjątkiem obsłużonym");
        try {
            System.out.println("try");
            throw new RuntimeException("Błąd");
        } catch (RuntimeException e) {
            System.out.println("catch");
        } finally {
            System.out.println("finally");
        }

        System.out.println("");
        System.out.println("3. Z wyjątkiem ponownie rzuconym");
        try {
            System.out.println("try");
            throw new RuntimeException("Błąd");
        } catch (RuntimeException e) {
            System.out.println("catch");
            throw e;
        } finally {
            System.out.println("finally");
        }
    }
}