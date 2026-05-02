public class Bird2 extends Animal2 {
    protected String featherType;
    
    public Bird2(int age, String featherType) {
        super(age);
        this.featherType = featherType;
    }
    
    // Original method
    public void layEggs() {
        System.out.println("Bird lays eggs");
    }
    
    // Overload 1: with number of eggs
    public void layEggs(int numberOfEggs) {
        System.out.println("Bird lays " + numberOfEggs + " eggs");
    }
    
    // Overload 2: with location
    public void layEggs(String location) {
        System.out.println("Bird lays eggs in " + location);
    }
    
    // Overload 3: with number and location
    public void layEggs(int numberOfEggs, String location) {
        System.out.println("Bird lays " + numberOfEggs + " eggs in " + location);
    }

    public void displayInfo() {
        System.out.print("I'm a " + this.getClass().getSimpleName().toLowerCase() 
            + " of " + age + " years old with " + featherType + " feathers");
    }
}