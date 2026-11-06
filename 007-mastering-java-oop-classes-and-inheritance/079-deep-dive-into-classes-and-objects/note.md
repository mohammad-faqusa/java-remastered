## 079 Deep Dive into Classes and Objects

### what is oop

- it is a way to model real-world objects a software objects which contian both data and code

### classed based programming

- blue prints for objects

### real world objects

- computer
- keyboard
- microphone
- ..

### object represented by

- state
    - computer example
        - the amount of ram it has
        - the operating system runnign
        - the hardrive size
        - the monitor size
    - ant example
        - age
        - number of legs
        - ...
- behaviour
    - computer
        - booting up
        - shooting doun
        - beebing
        - drawing something
    - ant
        - eating
        - drinking
        - running

### state and behaviour

- in software objects stores its state in fields, which can also be called **bariables or attributes**

### the class as the blue print

- a class describes the data (fields), and the behaviour (methods) , that are relevant to the real world objects
- a field is not static, it's called an instance field, and each object may have a different value stored for htis field
- static methdo can't be dependent on any one object's state, so it can't reference any instance members

### create project

- ClassesPart1
- create a class Car

### access modifiers for the class

- public
    - unrestricted access
- protected
    - allows the calsses in the same package, and any subclasses in other packages, to have access to the member
- private
    - private means that no other class can access this member

```java

public class Main {

    static void main() {

        Car car = new Car();

        car.describeCar();


    }
}

public class Car {

    private String make;
    private String model;
    private String color;
    private int doors;
    private boolean convertable;


    public void describeCar() {
        System.out.println(doors + "-Door " +
                color + " " +
                model + " " +
                (convertable ? "Convertable" : ""));
    }
}
```

- classes can be organized in gourps , called packages

### encapuslation

- two meanings
    - bundling of behaviour and attributes into a single object
    - hiding fields and some method from public access

```jshelllanguage


    Car car = new Car();

    car.describeCar();



```

- we describing the car , it prints null , because the attributes are not initialized yet
- 