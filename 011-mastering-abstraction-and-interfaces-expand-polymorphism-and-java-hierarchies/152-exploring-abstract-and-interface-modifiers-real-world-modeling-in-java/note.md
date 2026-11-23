## 152 Exploring Abstract & Interface Modifiers: Real-World Modeling in Java

### generalization and abstraction 

#### generalization 
- generalize the hiararchy 
- the base class is the most common 

#### abstraction 
- part of generalizing 
- generalize set of characterestics and behaviour into an abstract type. 

### java support abstraction 
- allows create a class hierarchy 
- create abstract classes 
- create interfaces 

### abstract method 
- has method signature and return type, but does not have body 
- is unimplemented 
- conceptually we understand the behaviour 

### concrrete method 
- has method body 
- is daid to implement an abstract method, if it overrides one 
- abstract and interfaces 
  - can have mix of abstract and concrete methods 

### mothod modifiees 
- public ,protected, ... 
- method modifiers 
  - abstract
    - the body is ommitted, can be only declared in abstract class or interface
  - static 
    - called a class method
  - final 
    - cannot be overriden 
  - default 
    - is only applicable to an interface 
  - native 
    - no body, but it is different from abstract 
    - the method body will be implemented in platform-dependent code, typically written in another programming language such as C. this is advanced topic and not generally commonly used, and we won't be covering it in this course
    - synchornized 
      - manages how multiple threads will access the code, this will be covered later 


```java

abstract class Animal {
    
    public abstract void move(); 
}

class Doc extends Animal {
    
    
}

abstract class  Mammal extends Animal { 
    
}
```

- always participates in inheritcance 
- the inheritced can be concrete or abstract 
- using private access modifier before abstracted methods, is invalid 