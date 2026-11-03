package Zad6;

public class Manager extends Employee{
    private String department;

    public Manager(String name, String department) {
        super(name);
        this.department = department;
    }

    @Override
    public void showInformation(){
        super.showInformation();

        System.out.println("Dzial: " + department);
    }
}
