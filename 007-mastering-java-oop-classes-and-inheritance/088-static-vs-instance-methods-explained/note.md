## 088 Static vs. Instance Methods Explained

### static mehtods

- declared with static
- can't access instance methods and instance variables directly
- usually used for operatiosn that don't require any data from instance , simply form  "this"
    - inside the static method, we can't use **this** keyword

### static method exmaple

```java

public class Calculator {

    public static void printSum(int a, int b) {
        System.out.println("sum= " + (a + b));
    }
}



```

- in the main :

```jshelllanguage

    Calculator.printSum(55, 100);

```

- so static methods don't require instance to be created

### instance method

- needs an instance first, by initiating with **new** keyword
- instance methods access
    - isntance methods and instance varaibes
    - static methods and static variables

### example

- the bark method

```java

public class Dog {

    private String name;

    public Dog(String name) {
        this.name = name;
    }

    public void bark() {
        System.out.println("woof");
    }

    public void printName() {
        System.out.println("the dog name is " + name);
    }


}


```

- in main

```jshelllanguage

    Dog rex = new Dog("rex");

    rex.bark();

```

### static or instance method ? 
- should be static ? 
  - does it use any fieds (instance varaibles) or instance methods ? 
    - yes : instance method 
    - no : static method 

