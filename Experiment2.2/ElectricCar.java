public class ElectricCar extends Car {
    private int batteryCapacity;
    
    public ElectricCar(String brand, int doors, int batteryCapacity) {
        super(brand, doors);
        this.batteryCapacity = batteryCapacity;
    }
    
    public void charge() {
        System.out.println(brand + " is charging. Battery: " + batteryCapacity + " kWh");
    }
}