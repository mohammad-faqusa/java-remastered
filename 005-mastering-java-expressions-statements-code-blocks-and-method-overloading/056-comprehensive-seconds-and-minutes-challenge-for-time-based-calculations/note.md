## 056 Comprehensive Seconds-And-Minutes Challenge For Time-Based Calculations

### seconds and minutes challenge 

- create two methods iwth the same name : `getDurationString`
  - first method 
    - pramater : int, seconds 
  - second method : 
    - parameter : minutes 
    - parameter : seconds 
  - both return string 
    - XXh YYm ZZs 


```java

public class Main {

    static void main() {
        
    }
    
    public static String getDurationString(int seconds) {
        if(seconds < 0) return ""; 
        
        int minutes = seconds / 60; 
        int remainedSeconds = seconds % 60; 
        
        return getDurationString(minutes, remainedSeconds); 
    }
    
    public static String getDurationString(int minutes , int seconds) {
        
        if(minutes >= 0 && seconds >= 0 && seconds <= 59) {
            
            int hours = minutes / 60; 
            int remainedMinutes = minutes % 60; 
            
            return String.format("%02dh %02dm %02ds", hours, remainedMinutes, seconds); 
        }
        
        return ""; 
    }
}
```