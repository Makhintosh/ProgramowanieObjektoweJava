package Zad13;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Main {
    public static void loadConfiguration(String path) throws ConfigurationException {
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            System.out.println(reader.readLine());
        } catch (IOException e) {
            throw new ConfigurationException("Nie udało się wczytać pliku konfiguracyjnego");
        }
    }

    static void main(String[] args) {
        try {
            loadConfiguration("brak_pliku_config.txt");
        } catch (ConfigurationException exception) {
            System.out.println("Wiadomość: " + exception.getMessage());
            System.out.println("Przyczyna: " + exception.getCause());
        }
    }
}
