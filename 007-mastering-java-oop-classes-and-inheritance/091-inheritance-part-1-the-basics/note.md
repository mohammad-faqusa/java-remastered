## 091 Inheritance - Part 1: The Basics

```mermaid
classDiagram
    animal
```

```mermaid
classDiagram
    Animal <|-- vertebrates 
    vertebrates <|-- Warm-blooded 
    vertebrates <|-- cold-blooded 
    Warm-blooded <|-- mammal 
    Warm-blooded <|-- bird
    mammal <|-- dog 
    mammal <|-- cat 
    cold-blooded <|-- fish 
    cold-blooded <|-- reptiles
    fish <|-- salamon 
    fish <|-- goldfish 
    
    class Animal {
        
        -String shape 
        
        +Animal() 
        +getShape() String
        +setShape(String shape) String
    }
```

### steps 

- create a prjoect inheritanc


- animal class 

```mermaid

classDiagram
    class Animal {
        -String type
        -String size
        -double weight
        
        +move(String speed)
        +makeNoise()
    }
```

- create the class animal 

```java

public class Animal {

    private String type;
    private String size;
    private double weight;

    public Animal(String type, String size, double weight) {
        this.type = type;
        this.size = size;
        this.weight = weight;
    }

    @Override
    public String toString() {
        return "Animal{" +
                "type='" + type + '\'' +
                ", size='" + size + '\'' +
                ", weight=" + weight +
                '}';
    }

    public void move(String speed) {
        System.out.println(type + " moves " + speed);
    }

    public void makeNoise() {
        System.out.println(type + " makes some kind of noise");
    }
}



```

#### now the dog class 


```mermaid

classDiagram
    class Animal {
        -String type
        -String size
        -double weight

        +move(String speed)
        +makeNoise()
    }
    
    Animal <|-- Dog 
    
    class Dog {
        -String earShape 
        -String tailShape
        
        +bark()
        +run()
        +walk()
        +wagTail() 
        
    }
```

### super() 
- is a lot like this() 
- it is a way to call a constructor on the super class directly from the sub class's constructor 
- Liek this(), has to be the first statement of the constructor 
- this() and super() never be called from the same constructor 
- if you don't make call to super(), java makes it for you using super's default constuctor 
- if super class does not have default constructor, then you must explicitly call super() 


- so we need to define a default constructor in animal, all call the super constructor of the 3 parameters 
```java

public class Animal {

    private String type;
    private String size;
    private double weight;

    public Animal(String type, String size, double weight) {
        this.type = type;
        this.size = size;
        this.weight = weight;
    }

    public Animal() {

    }

    @Override
    public String toString() {
        return "Animal{" +
                "type='" + type + '\'' +
                ", size='" + size + '\'' +
                ", weight=" + weight +
                '}';
    }

    public void move(String speed) {
        System.out.println(type + " moves " + speed);
    }

    public void makeNoise() {
        System.out.println(type + " makes some kind of noise");
    }
}


```

```java

public class Dog extends  Animal {

}

```
