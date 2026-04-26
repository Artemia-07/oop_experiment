public class FantasyRPG {
    public static void main(String[] args) {
        System.out.println("=== FANTASY RPG CHARACTER SYSTEM ===\n");

        Warrior warrior = new Warrior("Conan");
        Mage mage = new Mage("Merlin");

        System.out.println("--- Equipping Weapons ---");
        warrior.equipWeapon(new Sword(9));
        mage.equipWeapon(new Bow(85));    
        
        System.out.println("\n--- Character Status ---");
        warrior.displayStatus();
        mage.displayStatus();

        System.out.println("\n=== BATTLE BEGINS! ===");
        System.out.println(warrior.getName() + " the " + warrior.getCharacterClass() + " vs " + 
                          mage.getName() + " the " + mage.getCharacterClass() + "\n");
        
        int round = 1;
        while (warrior.isAlive() && mage.isAlive() && round <= 10) {
            System.out.println("--- Round " + round + " ---");

            if (warrior.isAlive()) {
                System.out.println(warrior.getName() + "'s turn:");
                warrior.buildRage();
                warrior.attack(mage);
                
                if (!mage.isAlive()) {
                    System.out.println("\n" + mage.getName() + " has been defeated!");
                    break;
                }
            }
 
            if (mage.isAlive()) {
                System.out.println("\n" + mage.getName() + "'s turn:");
                
                // Choose between spell and weapon attack based on mana
                if (mage.getHealth() < 30) {
                    // Emergency heal/restore
                    mage.restoreMana();
                }
                
                if (mage.getHealth() > 80) {
                    // Healthy mage prefers spells
                    mage.castSpellOn(warrior);
                } else {
                    // Weaker mage uses weapon
                    mage.attack(warrior);
                }
                
                // Mage occasionally restores mana
                if (round % 3 == 0) {
                    mage.restoreMana();
                }
                
                if (!warrior.isAlive()) {
                    System.out.println("\n" + warrior.getName() + " has been defeated!");
                    break;
                }
            }

            System.out.println("\n--- End of Round " + round + " Status ---");
            System.out.println(warrior.getName() + " HP: " + warrior.getHealth());
            System.out.println(mage.getName() + " HP: " + mage.getHealth());
            System.out.println();
            
            round++;
        }

        System.out.println("=== BATTLE CONCLUSION ===");
        if (warrior.isAlive() && mage.isAlive()) {
            System.out.println("The battle ends in a draw!");
        } else if (warrior.isAlive()) {
            System.out.println(warrior.getName() + " the " + warrior.getCharacterClass() + " emerges victorious!");
            System.out.println("Final HP: " + warrior.getHealth());
        } else if (mage.isAlive()) {
            System.out.println(mage.getName() + " the " + mage.getCharacterClass() + " emerges victorious!");
            System.out.println("Final HP: " + mage.getHealth());
        }

        System.out.println("\n=== DEMONSTRATING CHARACTER ABILITIES ===");

        System.out.println("\n--- Warrior Abilities ---");
        Warrior testWarrior = new Warrior("TestWarrior");
        testWarrior.displayStatus();
        testWarrior.buildRage();
        testWarrior.warCry();

        System.out.println("\n--- Mage Abilities ---");
        Mage testMage = new Mage("TestMage");
        testMage.displayStatus();
        testMage.castSpell("enemy");
        testMage.restoreMana();

        System.out.println("\n--- Weapon System ---");
        System.out.println("Sword damage: " + new Sword().getDamage());
        System.out.println("Bow damage: " + new Bow().getDamage());
        System.out.println("Sharp Sword (sharpness 10): " + new Sword(10).getDamage() + " damage");
        System.out.println("Long Bow (range 100): " + new Bow(100).getDamage() + " damage");

        System.out.println("\n--- Polymorphism in Action ---");
        System.out.println("Both Warrior and Mage are Characters, but respond differently:");
        Character[] characters = {warrior, mage};
        for (Character c : characters) {
            if (c.isAlive()) {
                System.out.println(c.getName() + " is a " + c.getCharacterClass() + " with " + c.getHealth() + " HP");
            }
        }

        System.out.println("\n--- MagicCaster Interface ---");
        MagicCaster caster = mage; // Mage implements MagicCaster
        System.out.println(mage.getName() + " can cast spells as a MagicCaster!");
        caster.castSpell("target");
    }
}
