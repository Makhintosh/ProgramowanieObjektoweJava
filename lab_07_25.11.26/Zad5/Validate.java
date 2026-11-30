package Zad5;

public class Validate {
    public void validateNames(String[] names) {
        class NameValidator {
            public boolean isValid(String name) {
                return name != null && !name.isEmpty() && name.length() >= 3;
            }
        }

        NameValidator validator = new NameValidator();

        for (String name : names) {
            if (validator.isValid(name)){
                System.out.println("Imie poprawne");
            } else {
                System.out.println("Imie niepoprawne");
            }
        }
    }
}
