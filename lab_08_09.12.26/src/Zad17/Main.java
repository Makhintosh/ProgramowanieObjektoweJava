package Zad17;

public class Main {
    static void main(String[] args) {
        saveUser(new User("Jan"));
        saveUser(new User("   "));
        saveUser(null);
    }

    public static void saveUser(User user) {
        if (user == null) {
            throw new IllegalArgumentException("Obiekt User nie może być null.");
        }

        if (user.getName() == null || user.getName().isBlank()) {
            throw new IllegalArgumentException("Nazwa użytkownika nie może być pusta ani null.");
        }

        databaseSave(user);
    }

    private static void databaseSave(User user) {
        System.out.println("Zapisano użytkownika: " + user.getName());
    }
}
