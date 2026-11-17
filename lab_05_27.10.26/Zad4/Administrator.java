package Zad4;

public class Administrator extends Employee {
    private int onCallHours;
    private double onCallHourlyRate;

    public Administrator(double baseSalary, String name, int onCallHours, double onCallHourlyRate) {
        super(baseSalary, name);
        this.onCallHours = onCallHours;
        this.onCallHourlyRate = onCallHourlyRate;
    }

    @Override
    public double calculateSalary() {
        return baseSalary + (onCallHours * onCallHourlyRate);
    }
}
