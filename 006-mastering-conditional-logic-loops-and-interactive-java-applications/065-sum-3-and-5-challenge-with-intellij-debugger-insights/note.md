## 065 Sum 3 And 5 Challenge With IntelliJ Debugger Insights

### sum 3 and 5 challenge 

- for in range 1 to 1000 inclusive 
- sum all that can be divided by 3 and 5 
- print the numbers met the conditions 
- break once find 5 numbers mit the condition 
- after breaking, print the sum of the numbers 
- type all code in the main method 


```java
public class Main {

    static void main() {
        
        int sum = 0; 

        for (int i = 1, count = 0; i <= 1000; i++) {
            if(count == 5)
                break;
            if(i % 3 == 0 && i % 5 == 0) {
                sum+= i ;
                count++;
                System.out.println(i);
            }
        }
    }
}
```


### intillij debugger 

#### the break point line 
- to add a break point , simply click on the line number , the red circle is marked 
- run with debug mode or shift + f9 
- we have seperate 3 windoes, if not, set seperate watches 
- we can add watches, to monitor the value of expressions we type, but becareful to modify the varaibles 

