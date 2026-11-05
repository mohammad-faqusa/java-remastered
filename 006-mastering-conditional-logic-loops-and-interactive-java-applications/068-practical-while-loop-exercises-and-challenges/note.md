## 068 Practical while Loop Exercises And Challenges

### steps 
- create isEvenNumber method 
- use while loop to test from 5 to 20, if even 

```java
public class Main {

    static void main() {
        
        int number = 4; 
        
        int oddCount = 0; 
        int evenCount = 0; 
        
        while (number <= 20) {
            number++;

            if(!isEven(number)) {
                oddCount++; 
                continue;
            }
            evenCount++; 
            System.out.println("the number " + number + " is even");

             
        }

        System.out.println("the number of odds" + oddCount);
        System.out.println("the number of evens" + evenCount);
        
        
    }
    
    public static boolean isEven(int number) {
        
        if(number % 2 == 0) return true; 
        
        return false; 
    }
}
```