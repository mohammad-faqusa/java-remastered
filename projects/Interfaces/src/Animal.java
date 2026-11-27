interface FlightEnabled {

    double MILES_TO_KM = 1.5609;
    double KM_TO_MILES = 0.62124;
    void takeOff();

    void fly();

    void land();
}

interface Trackable {

    void track();
}


public abstract class Animal {

    public abstract void move();

}
