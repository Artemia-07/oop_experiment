public class SmartHomeSimulation {
    public static void main(String[] args) {
        // Create Smart Home Hub
        SmartHomeHub hub = new SmartHomeHub();
        
        // Create devices
        SmartLight livingRoomLight = new SmartLight();
        SmartLight bedroomLight = new SmartLight();
        SmartThermostat thermostat = new SmartThermostat();
        SmartLock frontDoorLock = new SmartLock();
        
        // Add devices to hub
        System.out.println("=== Adding Devices to Hub ===");
        hub.addDevice(livingRoomLight);
        hub.addDevice(bedroomLight);
        hub.addDevice(thermostat);
        hub.addDevice(frontDoorLock);
        
        // List initial devices
        hub.listDevices();
        
        // Test specific device functionality
        System.out.println("\n=== Testing Specific Device Functions ===");
        livingRoomLight.turnOn();
        livingRoomLight.setBrightness(75);
        
        thermostat.turnOn();
        thermostat.setTemperature(22.5);
        
        frontDoorLock.turnOn();
        frontDoorLock.unlock();
        
        // Test hub functionality
        hub.turnAllOn(); // This will only turn on devices that are off
        
        // Check active device count
        System.out.println("\nActive devices: " + hub.getActiveDeviceCount());
        
        // Test turning all off
        hub.turnAllOff();
        
        // Test lock functionality when off
        System.out.println("\n=== Testing Lock without Power ===");
        frontDoorLock.lock(); // Should show error
        
        // Polymorphism demonstration
        System.out.println("\n=== Demonstrating Polymorphism ===");
        processControllableDevice(livingRoomLight);
        processControllableDevice(thermostat);
        processControllableDevice(frontDoorLock);
    }
    
    // Method to demonstrate polymorphism - can accept any Controllable device
    public static void processControllableDevice(Controllable device) {
        System.out.println("Processing: " + device.getClass().getSimpleName());
        device.turnOn();
        System.out.println("Device is now " + (device.isOn() ? "ON" : "OFF"));
        device.turnOff();
        System.out.println("Device is now " + (device.isOn() ? "ON" : "OFF"));
    }
}
