package Zad3;

public class Company {
    private String name;

    public Company(String name) {
        this.name = name;
    }

    public class Department {
        private String name;

        public Department(String name) {
            this.name = name;
        }

        public void printNames() {
            System.out.println("Nazwa firmy: " + Company.this.name);
            System.out.println("Nazwa działu: " + this.name);
            // Odwołanie się przy użyciu tylko this.name bierze name z lokalnej klasy, w której się znaduje
            // Za to, kiedy użyjemy Company.this.name to jawnie odwołujemy się do Company która ma taką samą nazwę zmiennej co nasz Department
        }
    }
}
