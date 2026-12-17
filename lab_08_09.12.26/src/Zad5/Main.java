package Zad5;

public class Main {
    static void main(String[] args) {
        BankAccount account = new BankAccount(500.00);
        double[] withdraws = {200.0, -50.0, 400.0};

        for (double amount : withdraws) {
            try {
                account.withdraw(amount);
                System.out.println("Wypłacono: " + amount);
            } catch (IllegalArgumentException e) {
                System.out.println("Błąd: " + e.getMessage());
            } catch (InsufficientFundsException e) {
                System.out.println("Błąd: " + e.getMessage());
            }
        }
    }
}
