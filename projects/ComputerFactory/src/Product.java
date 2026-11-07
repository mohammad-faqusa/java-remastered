public class Product {

    String model;
    String manufacturer;
    int width;
    int height;
    int depth;

    public Product(String model, String manufacturer) {
        this.model = model;
        this.manufacturer = manufacturer;
    }
}

class Monitor extends Product {

    int size;
    int resolution ;

    public Monitor(String model, String manufacturer, int size, int resolution) {
        super(model, manufacturer);
        this.size = size;
        this.resolution = resolution;
    }

    public Monitor(String model, String manufacturer) {
        super(model, manufacturer);
    }

    public void drawPixelAt(int x, int y, String color) {
        System.out.printf("drawing at %d %d with color %s %n", x, y , color);
    }
}

class Motherboard extends Product {

    int ramslt;
    int cardslt;
    String bios;

    public Motherboard(String model, String manufacturer, int ramslt, int cardslt, String bios) {
        super(model, manufacturer);
        this.ramslt = ramslt;
        this.cardslt = cardslt;
        this.bios = bios;
    }

    public Motherboard(String model, String manufacturer) {

        super(model, manufacturer);
    }

    public void loadProgram(String programName) {
        System.out.println("loading the program : " + programName);
    }
}

class ComputerCase extends Product {

    private String powerSupply;

    public ComputerCase(String model, String manufacturer) {
        super(model, manufacturer);
    }

    public ComputerCase(String model, String manufacturer, String powerSupply) {
        super(model, manufacturer);
        this.powerSupply = powerSupply;
    }

    public void pressPowerButtion() {
        System.out.println("power button pressed");
    }
}

