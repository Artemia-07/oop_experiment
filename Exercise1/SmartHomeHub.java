public class SmartHomeHub {
    private Controllable[] devices;
    private int deviceCount;
    
    public SmartHomeHub(int capacity) {
        devices = new Controllable[capacity];
        deviceCount = 0;
    }
    
    // Default constructor with capacity of 10
    public SmartHomeHub() {
        this(10);
    }
    
    public void addDevice(Controllable device) {
        if (deviceCount < devices.length) {
            devices[deviceCount] = device;
            deviceCount++;
            System.out.println("Device added to Smart Home Hub. Total devices: " + deviceCount);
        } else {
            System.out.println("Error: Hub is full. Cannot add more devices.");
        }
    }
    
    public void turnAllOn() {
        System.out.println("\n=== Turning all devices ON ===");
        for (int i = 0; i < deviceCount; i++) {
            if (!devices[i].isOn()) {
                devices[i].turnOn();
            } else {
                System.out.println("Device " + (i+1) + " is already on");
            }
        }
        System.out.println("Total active devices: " + getActiveDeviceCount());
    }
    
    public void turnAllOff() {
        System.out.println("\n=== Turning all devices OFF ===");
        for (int i = 0; i < deviceCount; i++) {
            if (devices[i].isOn()) {
                devices[i].turnOff();
            }
        }
        System.out.println("Total active devices: " + getActiveDeviceCount());
    }
    
    public int getActiveDeviceCount() {
        int count = 0;
        for (int i = 0; i < deviceCount; i++) {
            if (devices[i].isOn()) {
                count++;
            }
        }
        return count;
    }
    
    public void listDevices() {
        System.out.println("\n=== Current Devices in Hub ===");
        for (int i = 0; i < deviceCount; i++) {
            System.out.println((i+1) + ". " + devices[i].getClass().getSimpleName() + 
                               " - Status: " + (devices[i].isOn() ? "ON" : "OFF"));
        }
    }
}
