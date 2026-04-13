public class ConditionalOperators{
    public static void main(String[] args) {
        int a = 15;
        int b = 20;

        int max = (a > b) ? a : b;
        System.out.println("Maximum of " + a + " and " + b + " is: " + max);
        
        int number = 17;
        String result = (number % 2 == 0) ? "even" : "odd";
        System.out.println(number + " is " + result);
        
        int x = 10, y = 20, z = 15;
        int largest = (x > y) ? ((x > z) ? x : z) : ((y > z) ? y : z);
        System.out.println("Largest among " + x + ", " + y + ", " + z + " is: " + largest);
        
        int age = 18;
        String status = (age >= 18) ? "Adult" : "Minor";
        System.out.println("Age " + age + " - Status: " + status);
        
        int value = 25;
        int result2 = (value > 0) ? value * 2 : value * -1;
        System.out.println("Result: " + result2);
    }
}