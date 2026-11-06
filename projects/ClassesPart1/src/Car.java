public class Car {

    private String make;
    private String model;
    private String color;
    private int doors;

    private boolean convertable;

    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        if(make == null) make = "Unknown" ;
        String lowerCaseMake = make.toLowerCase();

        this.make = switch(lowerCaseMake) {
            case "holden", "porsche", "tesla" -> make;
            default ->"unknown";
        };
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getDoors() {
        return doors;
    }

    public void setDoors(int doors) {
        this.doors = doors;
    }

    public boolean isConvertable() {
        return convertable;
    }

    public void setConvertable(boolean convertable) {
        this.convertable = convertable;
    }

    public void describeCar() {
        System.out.println(doors + "-Door " +
                color + " " +
                model + " " +
                make + " " +
                (convertable ? "Convertable" : ""));
    }
}