public class Penguin extends Bird2 {
    private String habitat;
    
    public Penguin(int age, String featherType, String habitat) {
        super(age, featherType);
        this.habitat = habitat;
    }
    
    public void skating() {
        System.out.println("the skating() method is being executed ...");
    }
    
    public void display() {
        displayInfo();
        System.out.print(". And, I live in " + habitat);
        System.out.println();
        reproduce();
        layEggs();
        skating();
        System.out.println();
    }

    @Override
    public void makeSound() {
        System.out.println("Penguin says: Squawk! Squawk!");
    }
}