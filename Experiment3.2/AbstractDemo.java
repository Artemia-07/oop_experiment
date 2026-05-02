public class AbstractDemo {
    public static void main(String[] args) {

        Animal3 myCat = new Cat("Whiskers", 3);
        
        myCat.eat();           
        myCat.makeSound();     
        myCat.move();          
        
        System.out.println("Name: " + myCat.name);
        System.out.println("Age: " + myCat.age);
    }
}