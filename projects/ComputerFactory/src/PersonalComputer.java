public class PersonalComputer extends  Product {

    private String model;
    private String manufacture;
    private int width;
    private int height;
    private int depth;

    private ComputerCase computerCase;
    private Monitor monitor;
    private Motherboard motherboard;

    public PersonalComputer(String model, String manufacturer, String model1, String manufacture, int width, int height, int depth) {
        super(model, manufacturer);
        this.model = model1;
        this.manufacture = manufacture;
        this.width = width;
        this.height = height;
        this.depth = depth;
    }

    public PersonalComputer(String model, String manufacturer, String model1, String manufacture) {
        super(model, manufacturer);
        this.model = model1;
        this.manufacture = manufacture;
    }

    public ComputerCase getComputerCase() {
        return computerCase;
    }

    public Monitor getMonitor() {
        return monitor;
    }

    public Motherboard getMotherboard() {
        return motherboard;
    }
}
