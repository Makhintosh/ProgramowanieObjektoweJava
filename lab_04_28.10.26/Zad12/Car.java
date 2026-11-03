package Zad12;

public class Car extends Vehicle{
    private int numberOfDoors;

    public Car(String brand, int productionYear, int numberOfDoors) {
        super(brand, productionYear);
        this.numberOfDoors = numberOfDoors;
    }

    @Override
    public void startEngine() {
        System.out.println("Uruchamianie silnika samochodu");
    }

    @Override
    public void showInformation() {
        super.showInformation();
        System.out.println("Liczba drzwi: " + numberOfDoors);
    }
}
