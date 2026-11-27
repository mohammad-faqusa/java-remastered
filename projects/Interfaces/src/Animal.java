interface FlightEnabled {

    double MILES_TO_KM = 1.5609;
    double KM_TO_MILES = 0.62124;
    void takeOff();

    void fly();

    void land();

    default FlightStages transition(FlightStages stage) {
        System.out.println("transition is not implemented on " + this.getClass().getName());
        return null;
    }
}

interface Trackable {

    void track();
}

interface OrbitEarth extends FlightEnabled {

    void achieveOrbit();
}

enum FlightStages implements Trackable {
    GROUNDED, LAUNCH, CRUISE, DATA_COLLECTION;


    @Override
    public void track() {
        if(this != GROUNDED) {
            System.out.println("Monitoring " + this);
        }

    }
}


public abstract class Animal {

    public abstract void move();
}
