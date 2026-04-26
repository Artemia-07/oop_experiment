public class Goose extends Bird {
    private boolean isLeader;
    
    public Goose(int age, String featherType, boolean isLeader) {
        super(age, featherType);
        this.isLeader = isLeader;
    }
    
    public void flying() {
        System.out.println("the flying() method is being executed ...");
    }
    
    public void display() {
        displayInfo();
        if (isLeader) {
            System.out.print(". And, I am leader");
        }
        System.out.println();
        reproduce();
        layEggs();
        flying();
        System.out.println();
    }
}