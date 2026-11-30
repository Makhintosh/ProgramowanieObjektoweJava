package Zad2;

public class Main {
    static void main(String[] args) {
        BankAccount acc1 = new BankAccount("Igor Szatkowski", 1000000.67);
        BankAccount acc2 = new BankAccount("Anna Kryszak", 2.30);

        BankAccount.Transaction trans1 = acc1.new Transaction("Zakupy", -200.15);
        BankAccount.Transaction trans2 = acc2.new Transaction("Wypłata", 6300);

        trans1.print();
        trans2.print();

    }
}
