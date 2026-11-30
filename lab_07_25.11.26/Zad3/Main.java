package Zad3;

public class Main {
    static void main(String[] args) {
        Company company = new Company("Zakład pogrzebowy żyć nie umierać");
        Company.Department department = company.new Department("Operator łopaty");

        department.printNames();
    }
}
