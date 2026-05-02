public class Cat extends Animal3 {
    public Cat(String name, int age) {
        super(name, age);
    }
    
    @Override
    public void makeSound() {
        System.out.println(name + " says: Meow! Meow!");
    }
    
    @Override
    public void move() {
        System.out.println(name + " moves gracefully");
    }
}