## 077 Identifying Min And Max Values – A Final Control Flow Challenge

### Min and Max Challenge 

- prompt user to enter a number or any character to quit 
- validate the user input 
- if the user entered data is not a number quit the loop 
- keep track of min 
- keep track of max 


```java

public class Main {

    static void main() {
        
        
        int min = Integer.MAX_VLAUE; 
        int max = Integer.MIN_VALUE;
        int counter = 1; 
        Scanner sc = new Scanner(System.in); 

        System.out.println("Min Max tracker , you can press q to quit ");
        
        while(true) {

            System.out.println("Enter a number here : ");
            String number = sc.nextLine(); 
            
            if(number == "q") {
                System.out.println("quitting from the min max tracker "); 
            }
            
            try{
                int intNumber = Integer.parseInt(number); 
                
                if(min > intNumber) min = intNumber; 
                if(max < intNumber) max = intNumber; 
                
                
            } catch (NumberFormatException e) {
                System.out.println("Invalid Input... quitting from the application");
            }
            
        }

        System.out.println("Max = " + max);
        System.out.println("Min = " + min);
    }
}
```