## 080 Getters, Encapsulation, and Object Access

```java

public class Main {

    static void main() {

        Car car = new Car();

        car.describeCar();


    }
}

public class Car {

    private String make = "Tesla";
    private String model = "Ultra";
    private String color = "White";
    private int doors = 2;
    private boolean convertable = true;


    public void describeCar() {
        System.out.println(doors + "-Door " +
                color + " " +
                model + " " +
                (convertable ? "Convertable" : ""));
    }
}
```

```jshelllanguage


    Car car = new Car();

    car.describeCar();



```

- we describing the car , it prints null , because the attributes are not initialized yet
- null means the attribute has type but no reference to an object

### so lets assign vlaues to our attributes in car class

```java


private String make = "Tesla";
private String model = "Ultra";
private String color = "White";
private int doors = 2;
private boolean convertable = true;


```

### getter and setters 
- getter : retrieves the value of a private field and returns it 
- setter : sets the value of a private field. 

```java

public class Main {

    static void main() {

        Car car = new Car();

        car.describeCar();


    }
}

public class Car {

    private String make = "Tesla";
    private String model = "Ultra";
    private String color = "White";
    private int doors = 2;
    private boolean convertable = true;
    
    
    public String getMake() {
        return make; 
    }

    public void setMake(String make) {
        this.make = make;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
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
                (convertable ? "Convertable" : ""));
    }
}


```


