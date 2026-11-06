## 081 Setters, Object Creation, and OOP Practice

### in the car class

- add setters and getters

```jshelllanguage


    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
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



```

### this

- this is special keyword in java
- refer to the instance that was created when the object ws instantiated
- this is special reference name for hte object or instance, which can describe itself

```jshelllanguage

    public void setDoors(int doors) {
        this.doors = doors;
    }
```

### calling the method in main 

```java


public class Main {

    public static void main(String[] args) {

        Car car = new Car();

        car.setColor("yello");


    }
}


```