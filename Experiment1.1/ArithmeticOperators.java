public class ArithmeticOperators {
    public static void main(String[] args) {
        int a = 20;
        int b = 7;
        
        System.out.println("a = " + a + ", b = " + b);
        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b));  // Integer division
        System.out.println("a % b = " + (a % b));  // Modulus (remainder)
        
        // With floating-point numbers
        double x = 20.0;
        double y = 7.0;
        System.out.println("\nWith doubles:");
        System.out.println("x / y = " + (x / y));
    }
}
