package Zad5;

public class BankAccount {
    private double balance;

    public BankAccount(double initialBalance) {
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Saldo początkowe nie może być ujemne");
        }
        this.balance = initialBalance;
    }

    public double getBalance() {
        return balance;
    }

    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Kwota wpłaty musi być większa od 0");
        }
        if (amount > balance) {
            throw new InsufficientFundsException("Brak wystarczających środków");
        }

        balance -= amount;
    }
}
