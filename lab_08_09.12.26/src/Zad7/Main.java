package Zad7;

public class Main {
    public static void processElement(String[] array, int index) {
        try {
            String value = array[index];
            int number = Integer.parseInt(value);
            System.out.println("Indeks " + index + ": odczytano liczbę: " + number);
        } catch (NumberFormatException | IndexOutOfBoundsException exception) {
            System.out.println("Błąd przetwarzania elementu");
        }
    }


    static void main(String[] args) {
        String[] data = {"10", "abc", "30"};
        processElement(data, 0);
        processElement(data, 1);
        processElement(data, 5);
    }
}
