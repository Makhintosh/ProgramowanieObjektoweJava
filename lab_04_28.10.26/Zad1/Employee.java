package Zad1;

public class Employee extends Person {
    private String positon;

    public Employee(String lastName, String firstName, String positon) {
        super(lastName, firstName);
        this.positon = positon;
    }

    public void displayData(){
        System.out.println("Imie: " + getFirstName());
        System.out.println("Nazwisko: " + lastName);
        System.out.println("Stanowsiko " + positon);
    }
}
