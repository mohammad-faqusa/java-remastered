## 086 Understanding References, Objects, and Instances

### reference vs object vs instance vs class

- class
    - is a blueprint
- object
    - new operator
- instance
    - object cna also be known as an instance , instance of a class
- reference
    - address of the object
    - when copy the object, we usually copy its address

### house example

```java

public class House {

    private String color;

    public House(String color) {
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
}


public class Main {

    static void main(String[] args) {

        System.out.println(blueHouse.getColor());
        System.out.println(anotherHouse.getColor());

        anotherHouse.setColor("red");
        System.out.println(blueHouse.getColor());
        System.out.println(anotherHouse.getColor());

        House greenHouse = new House("green");
        anotherHouse = greenHouse;

        System.out.println(blueHouse.getColor());
        System.out.println(anotherHouse.getColor());
        System.out.println(greenHouse.getColor());
    }
}


```

### object without reference is lost in memory (garbage collection) {

```jshelllanguage

    House myHouse = new House("red"); // lost the reference 
    myHouse = new House("yello");
    new House("red"); // has no reference 

```
