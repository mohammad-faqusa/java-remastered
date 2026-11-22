public class Town {

    private String name;
    private int distance;

    public Town(String name, int distance) {
        this.name = name;
        this.distance = distance;
    }

    public String getName() {
        return name;
    }

    public int getDistance() {
        return distance;
    }

    @Override
    public String toString() {
        return "Town{" +
                "name='" + name + '\'' +
                ", distance=" + distance +
                '}';
    }
}
