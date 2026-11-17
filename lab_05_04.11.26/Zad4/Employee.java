package Zad4;

public class Employee {
    protected String name;
    protected double baseSalary;

    public Employee(double baseSalary, String name) {
        this.baseSalary = baseSalary;
        this.name = name;
    }

    public double calculateSalary() {
        return baseSalary;
    }

    public String getName() {
        return name;
    }
}
