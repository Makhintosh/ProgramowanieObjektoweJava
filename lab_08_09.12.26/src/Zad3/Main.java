package Zad3;

public class Main {
    public static void checkAge(int age) {
        if (age < 18) {
            throw new IllegalArgumentException("Wiek musi wynosić co najmniej 18");
        }
    }

    static void main(String[] args) {
        int[] ages = {15, 18, 20, -3};

        for (int age : ages) {
            try {
                checkAge(age);
                System.out.println("Wiek: " + age);
            } catch (IllegalArgumentException e) {
                System.out.println("Błędny wiek");
            }
        }
    }
}
