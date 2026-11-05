## 070 Revisiting The while And do-while Loops: A Complete Recap

```java

public class Main {

    static void main() {
        
        int number  = 0; 
        
        while (number < 15) {
            
            number++; 
            if(number <= 5) {

                System.out.println("skipping the nubmer " + number); 
                continue;
            }

            System.out.println("number = " + number);
            
            if(number >= 10) {
                System.out.println("breaking at " + number);
                break; 
            }
        }
    }
}
```

### the while and the do while 

#### examine loop conditions carefully 
-infinite 

### continue and break; 
- bot interrupt the loop process
- the continue starts a new interation but continue to iteratate through the loop 
- break statement exits the loop at the point. 

