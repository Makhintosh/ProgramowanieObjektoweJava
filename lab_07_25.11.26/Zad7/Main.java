package Zad7;

public class Main {
    static void main(String[] args) {
        Validator emailValidator = new Validator() {
            @Override
            public boolean isValid(String value) {
                return value != null && value.contains("@") && value.indexOf('.', value.indexOf('@')) != -1;
            }
        };

        System.out.println(emailValidator.isValid("igor.szatkowski@wp.pl"));
        System.out.println(emailValidator.isValid("Asia@homa@wp.pl"));
        System.out.println(emailValidator.isValid("igor.szatkowski.wp.pl"));
    }
}
