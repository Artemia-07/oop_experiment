public class Lion implements AnimalInterface {
    private String name;
    
    public Lion(String name) {
        this.name = name;
    }
    
    @Override
    public void makeSound() {
        System.out.println(name + " roars: ROARRR!");
    }
    
    @Override
    public void eat() {
        System.out.println(name + " eats meat");
    }
    
    @Override
    public void sleep() {
        System.out.println(name + " sleeps under a tree");
    }
}