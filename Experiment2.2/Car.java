public class Car extends Vehicle {
    protected int doors;
    
    public Car(String brand, int doors) {
        super(brand);
        this.doors = doors;
    }
    
    public void honk() {
        System.out.println(brand + " car goes Beep Beep!");
    }
}