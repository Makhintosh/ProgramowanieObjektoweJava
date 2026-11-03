package Zad12;

public class Motorcycle extends Vehicle{
    private int CC;

    public Motorcycle(String brand, int productionYear, int CC) {
        super(brand, productionYear);
        this.CC = CC;
    }

    @Override
    public void startEngine() {
        System.out.println("Odpalenie motocykla");
    }

    public void showYear(){
        System.out.println("Motocykl wyprodukowany w: " + productionYear);
    }
}
