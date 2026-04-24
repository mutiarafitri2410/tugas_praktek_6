public abstract class SmartDevice {
    protected String ipAddress; // atribut wajib

    // constructor untuk meng-set ipAddress
    public SmartDevice(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    // abstract method wajib: turnOn()
    public abstract void turnOn();
}