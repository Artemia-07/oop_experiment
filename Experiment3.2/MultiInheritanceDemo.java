public class MultiInheritanceDemo {
    public static void main(String[] args) {
        // Example 1: Duck
        Duck duck = new Duck("Donald");
        duck.display();
        
        // Example 2: Superhero
        System.out.println("\n=== Superhero ===");
        Superhero hero = new Superhero("ShadowMaster");
        hero.fight();
        hero.turnInvisible();
        hero.liftHeavyObjects();
        
        // Example 3: Using interface references (polymorphism)
        System.out.println("\n=== Interface References ===");
        Flyable f = new Duck("Daffy");
        f.fly(); 
        
        Swimmable s = new Duck("Daisy");
        s.swim(); 
    }
}