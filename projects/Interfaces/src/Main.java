import java.util.List;

public class Main {

    public static void main(String[] args) {

//        Bird bird = new Bird();

//        List<FlightEnabled> fliers = new LinkedList<>();


//        fliers.add(new Bird());
//        fliers.add(new Jet());
//        fliers.add(new OrbitEarth());
//        fliers.add(new Bird());

//        flyFlyers(fliers);
//        takeoffFliers(fliers);
//        flyer.move();
//        tracker.move();
//        animalBird.move();

//        FlightEnabled pegion = new Bird();
//        pegion.transition(null);

        Soldier solder = new Soldier();


        Defensive defensive = solder;

        defensive.advanceArmor(Armor.WOOD);

        Defensive defensive1 = new Archer();

        defensive1.advanceArmor(Armor.WOOD);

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
