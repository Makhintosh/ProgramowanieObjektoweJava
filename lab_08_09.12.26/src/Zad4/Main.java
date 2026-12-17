package Zad4;

public class Main {
    public static void validateEmail(String email) throws InvalidEmailException {
        if (email == null || email.isBlank()) {
            throw new InvalidEmailException("E-mail nie może być pusty");
        }

        int atIndex = email.indexOf("@");
        if (atIndex <= 0) {
            throw new InvalidEmailException("Brak znaku '@'");
        }

        int dotIndex = email.indexOf(".", atIndex);
        if (dotIndex == -1 || dotIndex == atIndex + 1 || dotIndex == email.length() - 1) {
            throw new InvalidEmailException("Brak kropki po znaku '@'");
        }
    }

    static void main(String[] args) {
        String[] emails = {
                "jan.kowalski@example.com",
                "niepoprawny-email.pl",
                "jan@brak_kropki",
                null,
                "@example.com",
                "jan@.pl",
                "jan@example."
        };

        for (String email : emails) {
            try {
                validateEmail(email);
                System.out.println("Poprawny e-mail");
            } catch (InvalidEmailException e) {
                System.out.println("Błąd: " + e.getMessage());
            }
        }
    }
}
