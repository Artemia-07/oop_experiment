public class OperationSwitch {
    public static void main(String[] args) {
        int z = 1;
        int x = 4, y = 2;
        switch (z) {
            case 0:
                System.out.println("x + y = " + (x+y));;
                break;
            case 1:
                System.out.println("x - y = " + (x-y));
                break;
            case 2:
                System.out.println("x * y = " + (x*y));
                break;
            case 3:
                System.out.println("x / y = " + (x/y));
                break;
            default:
                System.out.println("Error");
                break;
        }
    }
}
