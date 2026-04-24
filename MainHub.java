public class MainHub {
    public static void main(String[] args) {

        // Upcasting: SmartLamp disimpan sebagai SmartDevice
        SmartDevice device = new SmartLamp("192.168.1.12");

        // Memanggil method turnOn() dari SmartDevice
        device.turnOn();

        
        SmartLamp lamp = (SmartLamp) device;   // 🟡 DOWNCASTING: mengakses fitur khusus SmartLamp

        lamp.connectWifi(); // memanggil method yg tidak dimiliki SmartDevice
    }
}