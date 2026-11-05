## 067 The while And do-while Statements For Conditional Looping

### while loops 
- while 
- do while 
  - execute at least once 


```java

public class Main {

    static void main() {


        for (int i = 1; i <= 5; i++) {
            // to execute the statements 
        }
        
        // equivelent to for loop 
        int j = 1; 
        while( j <= 5 ) {
            // to execute the statments 
            
            j++; 
        }
        
        // infinite loop , needs break 
        
        while (true) {
            if(j > 5) {
                break; 
            }
            System.out.println(j);
            
        }
        
        boolean isReady = false; 
        
        do {

            System.out.println("running the do while");
            
        } while(isReady); 
    }
}
```


### continue statement 

```jshelllanguage
int number = 0; 
while (number < 50) {
    number +=5; 
    if(number % 25 == 0) {
        continue;
    }
    System.out.println(number + " ");
}
```