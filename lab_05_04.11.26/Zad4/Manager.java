package Zad4;

public class Manager extends Employee {
    private double teamBonusPercentage;

    public Manager(double baseSalary, String name, double teamBonusPercentage) {
        super(baseSalary, name);
        this.teamBonusPercentage = teamBonusPercentage;
    }

    @Override
    public double calculateSalary() {
        return baseSalary * (1 + teamBonusPercentage);
    }
}
