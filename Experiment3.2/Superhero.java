public class Superhero implements Fightable, Invisible, SuperStrength {
    private String heroName;
    
    public Superhero(String heroName) {
        this.heroName = heroName;
    }
    
    @Override
    public void fight() {
        System.out.println(heroName + " fights villains!");
    }
    
    @Override
    public void turnInvisible() {
        System.out.println(heroName + " turns invisible!");
    }
    
    @Override
    public void liftHeavyObjects() {
        System.out.println(heroName + " lifts a car with ease!");
    }
}