## 076 Hands-On Reading User Input Challenge For Practical Mastery

### readuing user input challenge

- read 5 valid numbers
- check if valid
    - if not , print invalid number
- hint the user for each number

```java

public class Main {


    static void main() {

        Scanner sc = new Scanner(System.in);
        
        int counter = 1;
        int sum = 0;

        while (counter <= 5) {
            System.out.println("Enter number #" + counter + ":");
            String nextNumber = scanner.nextLien();

            try {
                int number = Integer.parseInt(nextNumber); 
                counter++;
                sum += number; 
            } catch (NumberFormatException e) {
                System.out.println("Invalid Number");
                
            }

        }

        System.out.println("The sum of 5 numbers  = " + sum);
    }
}
```