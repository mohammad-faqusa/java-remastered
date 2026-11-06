## 087 Static vs. Instance Variables in Java

### static

- keyword static
- every instance of class has the same static variable
- if changes are made to that variable, all other instances of that class will see the effect of that change
- ClassName.staticVariable to call it

```java

public class Dog {

    static String genus = "Canis";

    void printData() {
        Dog d = new Dog();
        System.out.println(d.genus); // confusing 
        System.out.println(Dog.genus); // clearer 
    }
}


```

### static var usages

- storing counters
- generating unique ids
- storing a constant 1
- storing a value does not chagne, like PI
- creating and controlling to a shared resource
    - log file
    - database
    - input , output
    - stream

```java

public class Dog {

    private static String name;

    public Dog(String name) {
        Dog.name = name;
    }

    public void printName() {
        System.out.println("the dog name is " + name);
    }


}


```

```jshelllanguage

    Dog rex = new Dog("rex");
    Dog flutty = new Dog("flutty");

    rex.printName();
    flutty.printName();
```

### instance variables

- each instance has its own copy of an instance variable
- every instance can have different value
- instance varaibles represents the state of specific instance of class

- change the name to instance :

```java

public class Dog {

    private String name;

    public Dog(String name) {
        this.name = name;
    }

    public void printName() {
        System.out.println("the dog name is " + name);
    }


}



```

```jshelllanguage


    Dog rex = new Dog("rex");
    Dog flutty = new Dog("flutty");

    rex.printName(); // rex 
    flutty.printName(); // fluffy 

```