public class PolymorphismDemo {
    
    // Inner class
    static class AnimalSelector {
        public static Animal2 selectAnimal(int choice, int age, String featherType, boolean isLeader) {
            switch (choice) {
                case 1:
                    return new Goose(age, featherType, isLeader);
                case 2:
                    return new Duck(age, featherType, "grey");
                case 3:
                    return new Penguin(age, featherType, "South Pole");
                default:
                    return new Bird2(age, featherType);
            }
        }
    }
    
    // Command-line arguments
    public static void main(String[] args) {
        int choice;

        if (args.length == 0) {
            System.out.println("No choice provided. Using default: 1 (Goose)");
            choice = 1;  
        } else {
            choice = Integer.parseInt(args[0]);
        }
        
        Animal2 myAnimal = AnimalSelector.selectAnimal(choice, 3, "short", true);
        
        myAnimal.reproduce();
        
        if (myAnimal instanceof Bird2) {
            ((Bird2) myAnimal).layEggs();
            ((Bird2) myAnimal).makeSound();
        }
    }
}