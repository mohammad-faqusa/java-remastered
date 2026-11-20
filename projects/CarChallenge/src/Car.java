public class Car {
    private String description;

    public Car(String discription) {
        this.description = discription;
    }

    public void startEngine() {

        System.out.println("starting the engine");
        this.runEngine();
    }

    public void drive() {

        startEngine();
        System.out.println("driving");

    }

    protected void runEngine() {

        System.out.println("running the engine");
    }
}
