public class OverrideDemo {
    public static void main(String[] args) {
        Animal2[] animals = {
            new Goose(3, "medium", true),
            new Duck(2, "long", "grey"),
            new Penguin(5, "short", "South Pole")
        };
        
        for (Animal2 animal : animals) {
            animal.makeSound();  
        }
    }
}