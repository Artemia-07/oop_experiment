public class SmartThermostat implements Controllable {
    private boolean on;
    private double temperature;
    
    public SmartThermostat() {
        this.on = false;
        this.temperature = 20.0; // default temperature
    }
    
    @Override
    public void turnOn() {
        this.on = true;
        System.out.println("SmartThermostat turned on");
    }
    
    @Override
    public void turnOff() {
        this.on = false;
        System.out.println("SmartThermostat turned off");
    }
    
    @Override
    public boolean isOn() {
        return on;
    }
    
    public void setTemperature(double temp) {
        this.temperature = temp;
        if (on) {
            System.out.println("SmartThermostat temperature set to " + temperature + "°C");
        } else {
            System.out.println("Warning: Thermostat is off. Temperature set to " + temperature + "°C but won't take effect until turned on");
        }
    }
    
    public double getTemperature() {
        return temperature;
    }
}
