public class Car {

    private String make;
    private String model;
    private String color;
    private int doors;
    private boolean convertable;


    public void describeCar() {
        System.out.println(doors + "-Door " +
                color + " " +
                model + " " +
                (convertable ? "Convertable" : ""));
    }
}