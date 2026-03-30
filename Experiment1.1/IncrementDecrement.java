public class IncrementDecrement {
    public static void main(String[] args) {
        int a = 5;
        int b = 5;
        
        System.out.println("Initial a = " + a);
        System.out.println("Initial b = " + b);
        
        // Post-increment: returns value then increments
        System.out.println("a++ (post-increment): " + (a++));
        System.out.println("After a++: a = " + a);
        
        // Pre-increment: increments then returns value
        System.out.println("++b (pre-increment): " + (++b));
        System.out.println("After ++b: b = " + b);
        
        int c = 10;
        int d = 10;
        
        // Post-decrement
        System.out.println("c-- (post-decrement): " + (c--));
        System.out.println("After c--: c = " + c);
        
        // Pre-decrement
        System.out.println("--d (pre-decrement): " + (--d));
        System.out.println("After --d: d = " + d);
    }
}
