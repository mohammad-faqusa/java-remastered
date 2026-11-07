## 104 Building a Computer with Composition: Understanding Has-A vs. Is-A in Java

### composition 


### inheritance 


```mermaid

classDiagram
    Product <|-- PersonalComputer 
    Product <|-- Monitor 
    Product <|-- Motherboard 
    Product <|-- ComputerCase
    PersonalComputer *-- Monitor
    PersonalComputer *-- Motherboard
    PersonalComputer *-- ComputerCase
    
    class Monitor {
        size:int
        resolution:String
        
        drawPixelAt(int x, int y, String color)
    }
    
    class Motherboard {
        ramSlt:int
        cardSlt:int
        bios:String
        
        loadProgram(String program name)
    }
    
    class ComputerCase {
        
        powersupply:String
        
        pressPowerButton()
    }
```

### steps 
- create a project called `ComputerFactory`

### inheritcance vs composition 

- inheritance is a relationship 
- composition has a relationship 


### the java code 

```java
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



```

```java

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


}


```