public class Mage extends Character implements MagicCaster{
    private int mana;
    
    public Mage(String name) {
        super(name, 100, new Bow()); // Mages start with bow as backup weapon
        this.mana = 100;
    }
    
    public Mage(String name, Weapon weapon) {
        super(name, 100, weapon);
        this.mana = 100;
    }
    
    @Override
    public void castSpell(String target) {
        if (!isAlive()) {
            System.out.println(name + " is defeated and cannot cast spells!");
            return;
        }
        
        if (mana < 20) {
            System.out.println(name + " tries to cast a spell but doesn't have enough mana!");
            return;
        }
        
        String[] spells = {
            "FIREBALL", "ICE BOLT", "LIGHTNING STRIKE", "ARCANE MISSILE"
        };
        String spell = spells[random.nextInt(spells.length)];
        int damage = 25 + random.nextInt(16); // 25-40 damage
        
        mana -= 20;
        System.out.println(name + " casts " + spell + " on " + target + "!");
        System.out.println("  Deals " + damage + " magical damage!");
        System.out.println("  " + name + " mana: " + mana + "/100");
    }

    public void castSpellOn(Character target) {
        if (!isAlive()) {
            System.out.println(name + " is defeated and cannot cast spells!");
            return;
        }
        
        if (!target.isAlive()) {
            System.out.println(name + " cannot cast spell on " + target.getName() + " - target already defeated!");
            return;
        }
        
        if (mana < 20) {
            System.out.println(name + " tries to cast a spell but doesn't have enough mana! (Mana: " + mana + ")");
            return;
        }
        
        String[] spells = {"FIREBALL", "ICE BOLT", "LIGHTNING STRIKE", "ARCANE MISSILE"};
        String spell = spells[random.nextInt(spells.length)];
        int damage = 25 + random.nextInt(16); // 25-40 damage
        
        mana -= 20;
        System.out.println(name + " casts " + spell + " on " + target.getName() + "!");
        System.out.println("  Deals " + damage + " magical damage!");
        target.takeDamage(damage);
        System.out.println("  " + name + " mana: " + mana + "/100");
    }
    
    public void restoreMana() {
        mana = Math.min(100, mana + 30);
        System.out.println(name + " restores mana! (Mana: " + mana + "/100)");
    }
    
    @Override
    public String getCharacterClass() {
        return "Mage";
    }
}
