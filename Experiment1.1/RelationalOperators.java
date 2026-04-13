public class RelationalOperators {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        int c = 10;
        
        System.out.println("a = " + a + ", b = " + b + ", c = " + c);
        
        System.out.println("a < b: " + (a < b));
        System.out.println("a > b: " + (a > b));
        System.out.println("a <= c: " + (a <= c));
        System.out.println("b >= a: " + (b >= a));
        System.out.println("a == c: " + (a == c));
        System.out.println("a != b: " + (a != b));
        
        if (a < b) {
            System.out.println("\n" + a + " is less than " + b);
        }
        
        if (a == c) {
            System.out.println(a + " equals " + c);
        }
    }
}