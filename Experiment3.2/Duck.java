public class Duck implements Flyable, Swimmable, Runnable {
    private String name;
    
    public Duck(String name) {      
        this.name = name;
    }
    
    @Override
    public void fly() {
        System.out.println(name + " is flying in the sky");
    }
    
    @Override
    public void swim() {
        System.out.println(name + " is swimming in the pond");
    }
    
    @Override
    public void run() {
        System.out.println(name + " is running on the ground");
    }
    
    public void display() {
        System.out.println("\n=== " + name + " the Duck ===");
        fly();
        swim();
        run();
    }
}