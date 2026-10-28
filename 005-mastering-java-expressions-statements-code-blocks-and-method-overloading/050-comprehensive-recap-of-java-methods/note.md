## 050 Comprehensive Recap Of Java Methods

### method

- method can be a statement or epxression
- function and procedure
    - funciton : a method return a value
    - procedure : a method without returning a value
- declare a method
    - keyords :
        - public , static
        - return type
            - void , no data is returned
            - the return type can be primitive or class
    - name
        - lower camelcase
    - parameters
        - comma seperated
        - the calling method must pass argumetns with the same comparable type, same order as the delcaration

#### methods with return type

```jshelllanguage

    public static boolean isTooYoung(int age) {
        if (age < 21)
            return true;
        return false;
    }


```

#### void return type 
- here the return type is optional 

```jshelllanguage

    public static void isTooYoung(int age) {
        if (age < 21)
            return;
    }
```

#### the method signature 
- a method is uniquely defined by 
  - its name
  - number and type of parameters 

#### default values for parameters 
- methods can be defined with default values 
- but java doesn't support default values for parameters 


#### revisit the main method 
- jvm looks for main method when start runnign the program 
- 
```java
public class Main {
    public static void main(String[] args) {
        
    }
}
```
```java
public class Main {
    static void main() {

    }

    public static boolean isTooYoung(int age) {
        if (age < 21)
            return true;
        return false;
    }
}
```