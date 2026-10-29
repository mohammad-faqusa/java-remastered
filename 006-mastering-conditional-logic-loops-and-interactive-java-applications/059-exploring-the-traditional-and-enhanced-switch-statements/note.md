## 059 Exploring The Traditional And Enhanced Switch Statements

```java
public class Main {

    static void main() {

        int value = 3;
        if (value == 1) {
            System.out.println("the value was 1");
        } else if (value == 2) {
            System.out.println("the value was 2");
        } else {
            System.out.println("none of the above");
        }


        switch (value) {
            case 1:
                System.out.println("the value was 1");
                break;
            case 2:
                System.out.println("the value was 2");
                break;
            case 3:
            case 4:
            case 5:
                System.out.println(" 3 or 4 or 5");
                break; 
            default:
                System.out.println("none of the above");
        }
    }
}
```

### switch value types 
- valid switch types 
  - byte, short int char
  - Byte Short, Integer, Character 
  - String 
  - enum
- cannot use 
  - long, float , double or boolean 

### fall through in switch statement 
- once the condition is met, no more cases are checked, any code after will be exectued until the break statement 

