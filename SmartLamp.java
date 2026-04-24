public class SmartLamp extends SmartDevice implements Connectable {

    public SmartLamp(String ipAddress) {
        super(ipAddress);
    }

    // override abstract method turnOn()
    @Override
    public void turnOn() {
        System.out.println("Lampu menyala terang dengan IP " + ipAddress);
    }

    // override connectWifi()
    @Override
    public void connectWifi() {
        System.out.println("Lampu terhubung ke WiFi rumah");
    }
}