public class IncrementDecrement {
    public static void main(String[] args) {
        int a = 5;
        int b = 5;
        
        System.out.println("Initial a = " + a);
        System.out.println("Initial b = " + b);
        
        System.out.println("a++ (post-increment): " + (a++));
        System.out.println("After a++: a = " + a);
        
        System.out.println("++b (pre-increment): " + (++b));
        System.out.println("After ++b: b = " + b);
        
        int c = 10;
        int d = 10;
        
        System.out.println("c-- (post-decrement): " + (c--));
        System.out.println("After c--: c = " + c);
        
        System.out.println("--d (pre-decrement): " + (--d));
        System.out.println("After --d: d = " + d);
    }
}
