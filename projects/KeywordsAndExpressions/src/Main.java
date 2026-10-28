public class Main {

    public static void main(String[] args) {
        double kilometers = (100 * 1.609344);


        int health = 100;

        int highScore = 1001;

        if (health < 25 && highScore > 1000) {
            highScore = highScore - 1000;
        }

        System.out.println(highScore);
    }
}
