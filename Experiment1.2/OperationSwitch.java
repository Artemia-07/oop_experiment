public class OperationSwitch {
    public static void main(String[] args) {
        int x = 4, y = 2;
        int operation = 2;
        switch (operation) {
            case 0:
                System.out.println("x + y = " + (x+y));;
                break;
            case 1:
                System.out.println("x - y = " + (x-y));
            case 2:
                System.out.println("x * y = " + (x*y));
            case 3:
                System.out.println("x / y = " + (x/y));
            default:
                System.out.println("Error");
                break;
        }
    }
}
