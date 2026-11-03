package Zad7;

public class Laptop extends Computer{
    private int batteryCapacityWh;

    public Laptop(String manufacturer, int ramGB, int batteryCapacityWh) {
        super(manufacturer, ramGB);
        this.batteryCapacityWh = batteryCapacityWh;
    }

    public int getBatteryCapacityWh() {
        return batteryCapacityWh;
    }

    public void informacjeLaptopa(){
        System.out.println("Laptop marki " + getManufacturer() + " z " + getRamGB() + " GB ramu i " + getBatteryCapacityWh() + " Wh pojemności baterii");
    }
}
