package Zad7;

public class Device {
    private String manufacturer;

    public Device(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void information(){
        System.out.println("Urządzenie stworzone przez: " + manufacturer);
    }
}
