import java.util.Random;
public abstract class Character {
    protected String name;
    protected int health;
    protected Weapon weapon;
    protected Random random;
    
    public Character(String name, int health, Weapon weapon) {
        this.name = name;
        this.health = health;
        this.weapon = weapon;
        this.random = new Random();
    }
    
    public void attack(Character target) {
        if (!isAlive()) {
            System.out.println(name + " is defeated and cannot attack!");
            return;
        }
        
        if (!target.isAlive()) {
            System.out.println(name + " cannot attack " + target.getName() + " - target is already defeated!");
            return;
        }
        
        int damage = calculateDamage();
        System.out.println(name + " " + weapon.getAttackMessage());
        System.out.println("  Deals " + damage + " damage to " + target.getName() + "!");
        
        target.takeDamage(damage);
    }
    
    protected int calculateDamage() {
        // Base damage from weapon plus small random variation
        int baseDamage = weapon.getDamage();
        int variation = random.nextInt(11) - 5; // -5 to +5
        return Math.max(1, baseDamage + variation);
    }
    
    public void takeDamage(int damage) {
        health -= damage;
        if (health < 0) health = 0;
        System.out.println("  " + name + " health: " + health + "/???");
    }
    
    public void heal(int amount) {
        if (isAlive()) {
            health += amount;
            System.out.println(name + " heals for " + amount + " HP!");
        }
    }
    
    public boolean isAlive() {
        return health > 0;
    }
    
    public String getName() {
        return name;
    }
    
    public int getHealth() {
        return health;
    }
    
    public void equipWeapon(Weapon newWeapon) {
        this.weapon = newWeapon;
        System.out.println(name + " equips a new weapon!");
    }
    
    public void displayStatus() {
        System.out.println(name + " - HP: " + health + " | Weapon: " + weapon.getClass().getSimpleName());
    }
    
    public abstract String getCharacterClass();
}
