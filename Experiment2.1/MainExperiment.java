public class MainExperiment {
    public static void main(String[] args) {
        Oxygen oxygen = new Oxygen();
        oxygen.name = "Oxygen";
        oxygen.age = 16;

        Water water = new Water();
        water.purity = 250;

        AnimalDefault animal1 = new AnimalDefault(5);
        AnimalDefault animal2 = new AnimalDefault(4);

        animal1.metabolism(oxygen, water);

        System.out.println();

        AnimalDefault baby = animal1.reproduce(animal2);
        System.out.println("Baby animal age: " + baby.getAge());

        animal1.setAge(7);
        System.out.println("animal1 age: " + animal1.getAge());
        animal2.setAge(5);
        System.out.println("animal2 age: " + animal2.getAge());
    }
}