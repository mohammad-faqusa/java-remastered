## 057 Detailed Bonus Challenge Solution And Key Insights

- in this challenge we will add validation 

```java

public class Main {

    static void main() {

        System.out.println(getDurationString(3945));
        System.out.println(getDurationString(-65, 45));
        System.out.println(getDurationString(65, 45));
        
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