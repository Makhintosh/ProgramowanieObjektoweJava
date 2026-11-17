package Zad4;

public class Developer extends Employee {
    private double projectBonus;

    public Developer(double baseSalary, String name, double projectBonus) {
        super(baseSalary, name);
        this.projectBonus = projectBonus;
    }

    @Override
    public double calculateSalary() {
        return baseSalary + projectBonus;
    }
}
