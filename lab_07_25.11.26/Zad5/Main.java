package Zad5;

public class Main {
    static void main(String[] args) {
        String[] names = {
                "Jan",
                "Igor",
                "Anna",
                "Ul",
                null,
                ""
        };

        Validate val = new Validate();
        val.validateNames(names);
    }
}
