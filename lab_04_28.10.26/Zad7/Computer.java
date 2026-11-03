package Zad7;

public class Computer extends Device{
    private int ramGB;

    public Computer(String manufacturer, int ramGB) {
        super(manufacturer);
        this.ramGB = ramGB;
    }

    public int getRamGB() {
        return ramGB;
    }

    public void gigabajt(){
        System.out.println("Marka " + getManufacturer() + " ma " + getRamGB() + " GB ramu");
    }
}
