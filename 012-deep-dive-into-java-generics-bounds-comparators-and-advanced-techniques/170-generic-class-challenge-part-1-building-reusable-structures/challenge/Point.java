import java.util.Arrays;

public abstract class Point implements Mappable {

    private double[] location = new double[2];

    public Point(String location) {
        String[] locArray = location.split(",");

        this.location[0] = Double.valueOf(locArray[0]);
        this.location[1] = Double.valueOf(locArray[1]);
    }

    @Override
    public void render() {
        System.out.println(location());
    }

    private String location() {
        return Arrays.toString(location);
    }
}
