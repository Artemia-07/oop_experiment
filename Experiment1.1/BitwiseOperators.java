public class BitwiseOperators {
    public static void main(String[] args) {
        int a = 12;  
        int b = 10;  
        
        System.out.println("a = " + a + " (Binary: " + Integer.toBinaryString(a) + ")");
        System.out.println("b = " + b + " (Binary: " + Integer.toBinaryString(b) + ")");
        
        System.out.println("a & b = " + (a & b) + " (Binary: " + Integer.toBinaryString(a & b) + ")");
        
        System.out.println("a | b = " + (a | b) + " (Binary: " + Integer.toBinaryString(a | b) + ")");
        
        System.out.println("a ^ b = " + (a ^ b) + " (Binary: " + Integer.toBinaryString(a ^ b) + ")");
        
        System.out.println("\nTruth Table:");
        System.out.println("0 & 0 = " + (0 & 0));
        System.out.println("0 & 1 = " + (0 & 1));
        System.out.println("1 & 0 = " + (1 & 0));
        System.out.println("1 & 1 = " + (1 & 1));
    }
}