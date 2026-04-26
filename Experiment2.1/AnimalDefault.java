public class AnimalDefault {
    private int age;         

    public AnimalDefault(int age) {
        this.age = age;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void metabolism(Oxygen o, Water w) {
        System.out.println("metabolism() method is being executed");
        System.out.println("  Using: " + o.name + " (age: " + o.age + ") and Water with purity level of " + w.purity + "ppm");
        System.out.println("  Details:");
        System.out.println("  - Animal takes in oxygen and food");
        System.out.println("  - Converts food into energy (ATP)");
        System.out.println("  - Releases carbon dioxide and waste products");
        System.out.println("  - Maintains body temperature and cellular functions");
    }

    public AnimalDefault reproduce(AnimalDefault mate) {
        System.out.println("reproduce() method is being executed");
        System.out.println("  Mate age: " + mate.getAge());
        System.out.println("  Details:");
        System.out.println("  - Animal produces offspring with mate");
        
        int offspringAge = 0;  
        AnimalDefault offspring = new AnimalDefault(offspringAge);
        System.out.println("  - New offspring created with age: " + offspringAge);
        return offspring;
    }
}