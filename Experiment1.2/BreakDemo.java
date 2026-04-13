public class BreakDemo {
    public static void main(String[] args) {
        
        System.out.println("Printing numbers from 0 to 10, but stopping at 5:");
        
        for (int i = 0; i <= 10; i++) {
            if (i == 5) {
                System.out.println("Reached " + i + " — breaking out of loop.");
                break;  // Exits the loop immediately
            }
            System.out.print(i + " ");
        }
    }
}