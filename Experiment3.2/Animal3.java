public abstract class Animal3 {
    protected String name;
    protected int age;
   
    public Animal3(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    public void eat() {
        System.out.println(name + " is eating...");
    }

    public abstract void makeSound();
    public abstract void move();
}