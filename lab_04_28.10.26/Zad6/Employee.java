package Zad6;

public class Employee {
    private String name;

    public Employee(String name) {
        this.name = name;
    }

    public void showInformation(){
        System.out.println("Imie pracownika: " + name);
    }
}
