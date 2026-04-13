public class BitwiseComplementOperators{
    public static void main(String[] args) {
        int a = 12;
        
        System.out.println("a = " + a);
        System.out.println("Binary of a: " + Integer.toBinaryString(a));
        
        // Bitwise complement (~) inverts all bits
        int complement = ~a;
        
        System.out.println("~a = " + complement);
        System.out.println("Binary of ~a: " + Integer.toBinaryString(complement));
        
        // Formula: ~a = -(a + 1)
        System.out.println("\nVerification:");
        System.out.println("~(12) = " + ~12);
        System.out.println("-(12 + 1) = -" + (12 + 1));
        
        // Examples with different values
        System.out.println("\nMore examples:");
        System.out.println("~0 = " + ~0);
        System.out.println("~(-1) = " + ~(-1));
        System.out.println("~5 = " + ~5);
        System.out.println("~(-5) = " + ~(-5));
    }
}