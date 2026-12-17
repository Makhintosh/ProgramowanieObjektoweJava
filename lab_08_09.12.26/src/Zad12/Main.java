package Zad12;

public class Main {
    static void main(String[] args) {
        try (DatabaseConnection connection = new DatabaseConnection()) {
            connection.query();
        }
    }
}
