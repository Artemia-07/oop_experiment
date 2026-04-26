public class SmartLock implements Controllable {
    private boolean on; // represents if lock is powered
    private boolean locked;
    
    public SmartLock() {
        this.on = false;
        this.locked = true; // default to locked
    }
    
    @Override
    public void turnOn() {
        this.on = true;
        System.out.println("SmartLock powered on");
    }
    
    @Override
    public void turnOff() {
        this.on = false;
        System.out.println("SmartLock powered off");
    }
    
    @Override
    public boolean isOn() {
        return on;
    }
    
    public void lock() {
        if (on) {
            this.locked = true;
            System.out.println("SmartLock locked");
        } else {
            System.out.println("Error: SmartLock is not powered. Cannot lock");
        }
    }
    
    public void unlock() {
        if (on) {
            this.locked = false;
            System.out.println("SmartLock unlocked");
        } else {
            System.out.println("Error: SmartLock is not powered. Cannot unlock");
        }
    }
    
    public boolean isLocked() {
        return locked;
    }
}
