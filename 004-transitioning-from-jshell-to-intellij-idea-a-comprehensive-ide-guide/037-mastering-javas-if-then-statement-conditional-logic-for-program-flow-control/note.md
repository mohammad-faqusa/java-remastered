## 037 Mastering Java's if-then Statement: Conditional Logic for Program Flow Control

### if then 


#### conditional logic 
- execute based on true or false 

#### assignmen operator 

- = 
- == 
  - equality operator 


```java
public class FirstClass {
    public static void main(String[] args) {
        System.out.println("Hello Tim");


}


```
```jshelllanguage
        boolean isAlian = false;

        if(isAlian == false) { // 
            System.out.println("It is not alien!");
        }
    }
```

- the expression will return true and should be executed ; 

```jshelllanguage
        boolean isAlian = false;

        if(isAlian == true) { // 
            System.out.println("It is not alien!");
        }
    }
```
- and should not be executed 


#### multiple statements 

```jshelllanguage
        boolean isAlian = false;

        if(isAlian == true) { // 
            System.out.println("It is not alien!");
            System.out.println("and I am scared from aliens");
        }
    }
```

#### a block of codde 
- the code between curl braces {} 

```jshelllanguage
        if(isAlian == true) { // 
            System.out.println("It is not alien!");
            System.out.println("and I am scared from aliens");
        }
```