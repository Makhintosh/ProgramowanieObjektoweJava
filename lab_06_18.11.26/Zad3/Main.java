package Zad3;

public class Main {
    static void main(String[] args) {
        Employee dev = new Developer("Igor Szatkowski", 15000, 6900);
        Employee man = new Manager("Jack Off", 10000, 10);
        Employee sales = new Salesperson("Hue Jackman", 7000, 2500, 0.03);

        dev.printPayslip();
        man.printPayslip();
        sales.printPayslip();
    }
}
