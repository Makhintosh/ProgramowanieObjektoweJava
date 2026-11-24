package Zad9;

public class Main {
    static void main(String[] args) {
        Bird[] birds = {
                new Eagle("Orzeł"),
                new Sparrow("Wróbel"),
                new Penguin("Pingwin")
        };

        for (Bird bird : birds) {
            bird.eat();
        }

        for (Bird bird : birds) {
            if (bird instanceof Flyable flyingBird) {
                flyingBird.fly();
            }
        }
    }
}
