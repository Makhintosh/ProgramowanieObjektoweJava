package Zad14;

public class Main {
    public static int readNumber(String text) {
        return Integer.parseInt(text);
    }

    static void main(String[] args) {
        String[] tests = {"0", "42", "abc"};

        for (String text : tests) {
            try {
                int number = readNumber(text);
                System.out.println(number);
            } catch (NumberFormatException e) {
                System.out.println(text);
            }
        }
    }
}
