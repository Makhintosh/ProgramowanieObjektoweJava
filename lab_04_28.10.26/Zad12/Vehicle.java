package Zad12;

public class Vehicle {
    private String brand;
    protected int productionYear;

    public Vehicle(String brand, int productionYear) {
        this.brand = brand;
        this.productionYear = productionYear;
    }

    public void startEngine(){
        System.out.println("Uruchamianie silnika");
    }

    public void showInformation(){
        System.out.println("Marka: " + brand + ", rok: " + productionYear);
    }

    @Override
    public String toString() {
        return "Marka pojazdu: " + brand + ", rok produkcji: " + productionYear;
    }
}
