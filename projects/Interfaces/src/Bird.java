public class Bird extends Animal implements FlightEnabled , Trackable {


    @Override
    public void move() {
        System.out.println("the bird is moving the wings");
    }
}
