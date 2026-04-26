public class Animal {
    protected int age;
    
    public Animal(int age) {
        this.age = age;
    }
    
    // Original reproduce method
    public void reproduce() {
        System.out.println("Animal reproduces");
    }
    
    // Overload 1: with number of offspring
    public void reproduce(int numberOfOffspring) {
        System.out.println("Animal produces " + numberOfOffspring + " offspring");
    }
    
    // Overload 2: with method type
    public void reproduce(String method) {
        System.out.println("Animal reproduces via " + method);
    }
}