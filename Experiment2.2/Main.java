public class Main {
    public static void main(String[] args) {
        Bird2 bird = new Bird2(1, "short");
        bird.displayInfo();
        System.out.println();
        bird.reproduce();
        bird.layEggs();
        System.out.println();

        Goose goose = new Goose(3, "medium", true);
        goose.display();

        Duck duck = new Duck(2, "long", "grey");
        duck.display();

        Penguin penguin = new Penguin(5, "short", "South Pole");
        penguin.display();
    }
}