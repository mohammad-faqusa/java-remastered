public class Main {

    public static void main(String[] args) {

        Bird bird = new Bird();

        FlightEnabled flyer = bird;
        Trackable tracker = bird;
        Animal animalBird = bird;

        flyer.move();
        tracker.move();
        animalBird.move();
    }
}
