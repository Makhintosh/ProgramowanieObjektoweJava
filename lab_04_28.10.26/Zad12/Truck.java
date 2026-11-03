package Zad12;

public class Truck extends Vehicle{
    public int capacity;

    public Truck(String brand, int productionYear, int capacity) {
        super(brand, productionYear);
        this.capacity = capacity;
    }

    @Override
    public void showInformation() {
        System.out.println("Ładowność ciężarówki: " + capacity + "kg");
    }
}
