import java.util.LinkedList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        Bird bird = new Bird();

        List<FlightEnabled> fliers = new LinkedList<>();



        fliers.add(new Bird());
        fliers.add(new Jet());
//        fliers.add(new OrbitEarth());
//        fliers.add(new Bird());

        flyFlyers(fliers);
        takeoffFliers(fliers);
//        flyer.move();
//        tracker.move();
//        animalBird.move();
    }

    private static void flyFlyers(List<FlightEnabled> fliers) {

        for (FlightEnabled flier : fliers) {
            flier.fly();
        }
    }

    private static void takeoffFliers(List<FlightEnabled> fliers) {

        for (FlightEnabled flier : fliers) {
            flier.takeOff();
        }
    }

    private static void inFlight(FlightEnabled flier) {
        flier.takeOff();
        flier.fly();
        if(flier instanceof Trackable tracked) {
            tracked.track();
        }
        flier.land();
    }
}
