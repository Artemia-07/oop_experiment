import java.util.Random;
import java.util.stream.IntStream;

public class LoopProgram { 
    public static void main(String[] args) {
        
    System.out.println("Using for loop:");
    // For loop
    for (int i = 1; i < 10; i++) {
        System.out.print(i + " ");
    }
    
    System.out.println("\n\nUsing while loop:");
    // While loop
    int i = 1;
    while (i < 10) {
        System.out.print(i + " ");
        i++;
    }
    
    System.out.println("\n\nUsing do-while loop:");
    // Do-while loop
    int j = 1;
    do {
        System.out.print(j + " ");
        j++;
    } while (j < 10);
    
    System.out.println();
}
}