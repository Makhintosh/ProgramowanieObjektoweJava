package Zad6;

public class Main {
    static void main(String[] args) {
        int minimumLength = 5;
        //minimumLength = 10;

        class Validator {

            public boolean isValid(
                    String value
            ) {
                return value != null
                        && value.length()
                        >= minimumLength;
                // effectively final to wartość, która nigdy nie zostaje zmieniona.
                // Ponowne użycie minimumLenght odebrał zmiennej status effectively final
            }
        }
    }
}
