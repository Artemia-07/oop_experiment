public class OverloadDemo {
    public static void main(String[] args) {
        Bird2 bird = new Bird2(2, "short");

        bird.layEggs();                    
        bird.layEggs(3);                  
        bird.layEggs("a nest");          
        bird.layEggs(5, "a cave");        
    }
}