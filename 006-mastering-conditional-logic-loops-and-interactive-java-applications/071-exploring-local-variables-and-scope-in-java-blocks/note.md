## 071 Exploring Local Variables And Scope In Java Blocks

### local varaibles 
- they are local, because it is available for use by the code block in which it was declared 

```jshelllanguage

{
    int firstVariable = 5; 
    int secondVariable = 10; 
    
    if(firstVariable > 0) {
        System.out.println(secondVariable);
    }
}
```

### scope 
- in scope : means the variable can be used by an executing block or any nestsed blocks 
- out of scope : means the variable is no longer available and cannot be used 

### why are local var out of scope ? 

```jshelllanguage
public static void aMethod(boolean aBoolean) {
    if(aBoolean) {
        int counter = 10; 
    }

    System.out.println(counter); // out of scope 
}
```

### scope best practice 
- declare and intialize variables in the same place as possible 
- declare var in the narrowest scope possible 


### for loop 
- the variable i , isn't accessible out of the loop 

### switch statement 

```jshelllanguage

public static void aMethod(int vlaue) {
    
    switch (value) {
        
        case 1: 
            int i = 10; 
            break ; 
        default : 
            i = value; // this is ok
            System.out.println(i); // this is ok 
            break; 
    }

    System.out.println(i); // error : out of scope 
}
```


```jshelllanguage

public static void aMethod(int vlaue) {
    
    switch (value) {
        
        case 1:
            System.out.println(i); // this is not ok, i  declared below 
            break; 
        case 2: 
            int i = 10; 
            break ; 
        default : 
            i = value; // this is ok
            System.out.println(i); // this is ok 
            break; 
    }

    System.out.println(i); // error : out of scope 
}
```