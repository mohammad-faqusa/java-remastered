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

    public PersonalComputer(String model, String manufacturer,ComputerCase computerCase, Monitor monitor, Motherboard motherboard) {
        super(model, manufacturer);
        this.computerCase = computerCase;
        this.monitor = monitor;
        this.motherboard = motherboard;
    }

//    public ComputerCase getComputerCase() {
//        return computerCase;
//    }
//
//    public Monitor getMonitor() {
//        return monitor;
//    }
//
//    public Motherboard getMotherboard() {
//        return motherboard;
//    }
    private void drawLogo() {
        monitor.drawPixelAt(1200, 50, "yello");
    }

    public void powerUp() {
        computerCase.pressPowerButtion();
        drawLogo();
    }
}
