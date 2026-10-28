```java

public class SpeedConverter {
    // write code here
    
    public static double toMilesPerHour(doulbe kilometerPerHour) {
        if(kilometerPerHour < 0) return -1; 
        
        return Math.round(kilometerPerHour * 0.621371); 
    }
    
    public static void printConversion(double kilometersPerHour) {
        if(kilometersPerHour < 0) {
            System.out.println("Invalid Value");
            return; 
        }
        System.out.println(kilometersPerHour + " km/h = " + toMilesPerHour(kilometersPerHour) + "mi/h");
    }
}

```