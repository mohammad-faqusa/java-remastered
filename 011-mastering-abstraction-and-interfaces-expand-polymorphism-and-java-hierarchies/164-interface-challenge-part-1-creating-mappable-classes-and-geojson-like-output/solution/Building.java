public class Building implements Mappable{

    private String name;
    private UsageType usage;

    public Building(String name, UsageType usage) {
        this.name = name;
        this.usage = usage;
    }

    @Override
    public String getLabel() {
        return name + " is a " + usage;
    }

    @Override
    public Geometry getShape() {
        return Geometry.POINT;
    }

    @Override
    public String getMarker() {
        return switch(usage) {
            case ENTERTAINMENT -> Color.GREEN + " " + PointMaker.TRIANGLE;
            case GOVERNMENT -> Color.RED + " " + PointMaker.STAR;
            default -> Color.BLACK + " " + PointMaker.CIRCLE;
        };
    }
}
