package Zad4;

public class Main {
    static void main(String[] args) {
        PasswordValidator validator = new PasswordValidator();

        String pass1 = "abc";
        String pass2 = "qwert12345";

        System.out.println("Czy poprawne: " + validator.isValid(pass1) + " Message: " + validator.getValidationMessage(pass1));
        System.out.println("Czy poprawne: " + validator.isValid(pass2) + " Message: " + validator.getValidationMessage(pass2));
    }
}
