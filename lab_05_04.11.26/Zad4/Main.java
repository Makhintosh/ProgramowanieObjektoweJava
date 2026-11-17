package Zad4;

public class Main {
    static void main(String[] args) {
        Employee[] employees = {
                new Developer(12000, "Igor Szatkowski", 2500),
                new Tester(6700, "Anna Nowak", 15, 250),
                new Manager(15000, "Krzysztof Wiśniewski", 0.25),
                new Administrator(10000, "Tomasz Woźniak", 10, 150)
        };

        for (Employee employee : employees) {
            System.out.println(employee.getName() + ": " + employee.calculateSalary() + "Zł");
        }
    }
}
