public class Duck extends Bird2 {
    private String color;
    
    public Duck(int age, String featherType, String color) {
        super(age, featherType);
        this.color = color;
    }
    
    public void floating() {
        System.out.println("the floating() method is being executed ...");
    }
    
    public void display() {
        displayInfo();
        System.out.print(". And, I am a " + color + " duck");
        System.out.println();
        reproduce();
        layEggs();
        floating();
        System.out.println();
    }

    @Override
    public void makeSound() {
        System.out.println("Duck says: Quack! Quack!");
    }
}