public class InterfaceDemo {
    public static void main(String[] args) {
        
        AnimalInterface myLion = new Lion("Simba");
        
        myLion.makeSound();
        myLion.eat();
        myLion.sleep();
    }
}