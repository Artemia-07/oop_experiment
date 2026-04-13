public class StringCheck {
    public static void main(String[] args) {
        String str1 = "Hello";
        String str2 = "Hello";
        String str3 = "World";
        
        System.out.println("str1 equals str2: " + str1.equals(str2));
        System.out.println("str1 equals str3: " + str1.equals(str3));
        
        String str4 = "HELLO";
        System.out.println("str1 equals str4 (ignore case): " + str1.equalsIgnoreCase(str4));
        
        System.out.println("str1 == str2: " + (str1 == str2));
    }
}
