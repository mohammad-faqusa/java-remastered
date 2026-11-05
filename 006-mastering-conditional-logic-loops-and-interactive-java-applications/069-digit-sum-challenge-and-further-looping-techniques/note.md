## 069 Digit Sum Challenge And Further Looping Techniques

- write method sumDigits 
  - single parameter int 
  - return int 
  - if negative, return -1; 

```java

public class Main {

    static void main() {
        
        
    }
    
    public static int sumDigits(int number) {
        if(number < 0) return -1; 
        int sum = 0; 
        
        while(number > 0) {
            sum += number % 10; 
            number /= 10; 
        }
        
        return sum; 
    }
}
```