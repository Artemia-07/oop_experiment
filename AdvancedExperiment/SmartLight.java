public class SmartLight implements Controllable {
    private boolean on;
    private int brightness;
    
    public SmartLight() {
        this.on = false;
        this.brightness = 0;
    }
    
    @Override
    public void turnOn() {
        this.on = true;
        System.out.println("SmartLight turned on");
    }
    
    @Override
    public void turnOff() {
        this.on = false;
        this.brightness = 0;
        System.out.println("SmartLight turned off");
    }
    
    @Override
    public boolean isOn() {
        return on;
    }
    
    public void setBrightness(int level) {
        if (level < 0) level = 0;
        if (level > 100) level = 100;
        this.brightness = level;
        if (on) {
            System.out.println("SmartLight brightness set to " + brightness + "%");
        } else {
            System.out.println("Warning: Light is off. Brightness set to " + brightness + "% but won't take effect until light is turned on");
        }
    }
    
    public int getBrightness() {
        return brightness;
    }
}