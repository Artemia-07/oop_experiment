public class Warrior extends Character {
    private int rage;
    
    public Warrior(String name) {
        super(name, 150, new Sword());
        this.rage = 0;
    }
    
    public Warrior(String name, Weapon weapon) {
        super(name, 150, weapon);
        this.rage = 0;
    }
    
    @Override
    protected int calculateDamage() {
        int baseDamage = super.calculateDamage();
        if (rage > 50) {
            System.out.println("  " + name + " unleashes a RAGE-powered strike!");
            return baseDamage + 20;
        }
        return baseDamage;
    }
    
    public void buildRage() {
        rage = Math.min(100, rage + 20);
        System.out.println(name + "'s rage builds! (Rage: " + rage + "/100)");
    }
    
    public void warCry() {
        if (rage >= 50) {
            System.out.println(name + " roars a mighty WAR CRY! Attack power increased!");
            rage -= 50;
        } else {
            System.out.println(name + " tries to war cry but lacks sufficient rage!");
        }
    }
    
    @Override
    public String getCharacterClass() {
        return "Warrior";
    }
}
