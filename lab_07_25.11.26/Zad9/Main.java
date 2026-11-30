package Zad9;

public class Main {
    static void main(String[] args) {
        Task counter = new Task() {
            private int counter = 0;

            @Override
            public void execute() {
                counter++;
                System.out.println("Counter: " + counter);
            }
        };

        counter.execute();
        counter.execute();
        counter.execute();
        counter.execute();
        counter.execute();
    }
}
