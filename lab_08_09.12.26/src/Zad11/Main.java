package Zad11;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Main {
    public static void printFile(String path) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        }
    }

    static void main(String[] args) {
        try {
            printFile("src/Zad11/data.txt");
        } catch (IOException e) {
            System.out.println("Błąd odczytu " + e.getMessage());
        }

        try {
            printFile("src/Zad11/brak.txt");
        } catch (IOException e) {
            System.out.println("Błąd odczytu " + e.getMessage());
        }
    }
}
