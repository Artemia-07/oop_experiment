import java.util.Random;
public class Sword implements Weapon {
    private int sharpness;
    
    public Sword() {
        this.sharpness = 5;
    }
    
    public Sword(int sharpness) {
        this.sharpness = Math.max(1, Math.min(10, sharpness));
    }
    
    @Override
    public int getDamage() {
        return 15 + (sharpness * 2);
    }
    
    @Override
    public String getAttackMessage() {
        String[] messages = {
            "slashes fiercely with a gleaming sword!",
            "performs a devastating sword strike!",
            "executes a masterful blade technique!",
            "lunges forward with a precise thrust!"
        };
        return messages[new Random().nextInt(messages.length)];
    }
    
    public int getSharpness() {
        return sharpness;
    }
}
