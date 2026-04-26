import java.util.Random;
public class Bow implements Weapon {
    private int range;
    
    public Bow() {
        this.range = 70;
    }
    
    public Bow(int range) {
        this.range = Math.max(30, Math.min(100, range));
    }
    
    @Override
    public int getDamage() {
        return 10 + (range / 10);
    }
    
    @Override
    public String getAttackMessage() {
        String[] messages = {
            "fires a precise arrow from afar!",
            "lets loose a whistling arrow!",
            "unleashes a rapid volley of arrows!",
            "shoots a perfectly aimed shot!"
        };
        return messages[new Random().nextInt(messages.length)];
    }
    
    public int getRange() {
        return range;
    }
}
