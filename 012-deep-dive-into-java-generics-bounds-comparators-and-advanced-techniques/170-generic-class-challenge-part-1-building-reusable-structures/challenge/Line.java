import java.util.Arrays;

public abstract class Line implements Mappable {
    private double [][] locations ;

    @Override
    public void render() {

        System.out.println("Render " + this + " as LINE ( " + locations() + " )");
    }

    public Line(String... locations) {
        this.locations = new double[locations.length][];

        int index = 0;

        for (String location : locations) {
            this.locations[index++] = Mappable.stringToLatLon(location);
        }
    }

    private String locations() {
        return Arrays.deepToString(locations);
    }

    @Override
    public String toString() {
        return this.getClass().getName();
    }
}
