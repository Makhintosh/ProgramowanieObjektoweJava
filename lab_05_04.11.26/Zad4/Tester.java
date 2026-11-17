package Zad4;

public class Tester extends Employee {
    private int bugsFound;
    private double ratePerBug;

    public Tester(double baseSalary, String name, int bugsFound, double ratePerBug) {
        super(baseSalary, name);
        this.bugsFound = bugsFound;
        this.ratePerBug = ratePerBug;
    }

    @Override
    public double calculateSalary() {
        return baseSalary + (bugsFound * ratePerBug);
    }
}
