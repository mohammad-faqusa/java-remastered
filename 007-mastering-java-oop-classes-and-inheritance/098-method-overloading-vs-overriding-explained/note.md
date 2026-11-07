## 098 Method Overloading vs. Overriding Explained

- overloading
  -methods with same name, but different parameters
    - the return type may or may not different
    - we can overload static or instance methods

- overriding
    - defining a method in a child class that exests in the parent class with the same signature
    - it is runtime polymorephism or dynamic method
    - it is recommended to add @override
        - even it is not required, but it is a way to get the compiler to flag an error
    - we can't override **static** methods

- overriding rules
    - same signature
    - the return type can be a subclass of the return type in the parent class
    - it can't have lower access modifier , it can't have mroe restrictive access privileges
        - for exmaple , if parent class has protected, then the child could be not private

    - only intherited methods can be overriden
    - constructors and private methods cannot be overriden
    - final methods cannot be overriden
    - a subclass use super.methodName (), to call the superclass version of an overriden method
- overriding :

```java

public class Dog {

    public void bark() {

    }


}

public class Hasky extends Dog {

    @Override
    public void bark() {

    }
}
```

- overloading :

```java
public class Dog {

    public void bark() {

    }

    public void bark(int number) {

    }
}


```

### overriding vs overloading

| method overloading                                               | method overriding                                                             |
|------------------------------------------------------------------|-------------------------------------------------------------------------------|
| to reuse method name with different parameters                   | to override the behaviour which the class has inherited from the parent class |
| usually in a single class, but can be also used in a child class | always in two classes                                                         |
| must have different parameters                                   | must have the same paraters                                                   |
| may have different return types                                  | must have the same return type or covariant return type  (child class)        | 
| may have different access modifieres                             | must not have lower access modifier but may have a higher access modifier     |
| mey through different exceptions                                 | must not through a new or broader checked exception                           |

### overriding with covarient return type 
- for example overriding the methdo clone() 
- convert the return type from Object, to the class name 

```jshelllanguage

@Override 
protected Object clone() throws CloneNotSupportedException {
    return super.clone(); 
}
```

```java

public class Person {
    
    @Override 
    public Person clone() {
        
        return new Person(name, birthDate); 
    }
}
```
