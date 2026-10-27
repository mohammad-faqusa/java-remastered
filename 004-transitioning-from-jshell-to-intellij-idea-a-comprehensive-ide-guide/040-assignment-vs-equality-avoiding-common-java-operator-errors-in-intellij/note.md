## 040 Assignment vs. Equality: Avoiding Common Java Operator Errors in IntelliJ

### the challenge 
- create newValue var = 50 

```jshelllanguage

        int newValue = 50; 
        
        if(newValue = 50) {
            System.out.println("This is an error");
        }
        
        // error in = operator , it should be ==

```

- but here it is not compiler error with boolean 

```jshelllanguage

    boolean isCar = false;

    if (isCar = true) {
        System.out.println("This is not supposed to happen ");
    }
```

#### using ! mark 

```jshelllanguage

    if (!isCar) {
        System.out.println("It is not a car");
    }
```

