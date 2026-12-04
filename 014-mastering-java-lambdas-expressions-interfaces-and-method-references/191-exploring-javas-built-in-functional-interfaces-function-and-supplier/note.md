## 191 Exploring Java's Built-In Functional Interfaces: Function and Supplier


### the function interface 

| interface name   |method signature    |
|---|---|
|funciton    |r apply (t)    |
|bifunciton    |r apply (t , u)   |
|unaryoperator    |t apply (t)    |
|binaryoperator    |t apply (t , t)    |


### a function interface lambda expression
- takes string s , and split string returning array of string 
- the argumetn type is T , and the result is R 
- example : split function

|example of lambda expression for function    |function method    |variable declaration for this example    |
|---|---|---|
|s -> s.split(",")   |r apply (t)    |funciton <String , String[]> f1    |

```java

public class Main {
    
    public static void main(String[] args) {
        
        
        
    }
    
   
}
```

### the supplier interface
- takes no args, then returns T 

