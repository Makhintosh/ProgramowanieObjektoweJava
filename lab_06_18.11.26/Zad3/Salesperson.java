package Zad3;

public class Salesperson extends Employee {
    private double salesAmount;
    private double commissionRate;

    public Salesperson(String name, double baseSalary, double salesAmount, double commissionRate) {
        super(name, baseSalary);
        this.salesAmount = salesAmount;
        this.commissionRate = commissionRate;
    }

    @Override
    public double calculateSalary() {
        return baseSalary + (salesAmount * commissionRate);
    }
}
