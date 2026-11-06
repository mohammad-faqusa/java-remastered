## Coding Exercise 028: Interactive Summation And Average Calculator From User Input
# 🌟 Interactive Summation And Average Calculator From User Input

JAVA MASTERCLASS • CODING CHALLENGE

## 🎯 Challenge Description

Write a method called `inputThenPrintSumAndAverage` that does not have any parameters.

The method should not return anything (`void`) and it needs to keep reading `int` numbers from the keyboard.

When the user enters something that is not an `int`, then it needs to print a message in the format:

```
SUM = XX AVG = YY
```

## XX

Represents the sum of all entered numbers of type `int`.

## YY

Represents the calculated average of all numbers of type `long`.

## 🧪 Examples of Input/Output

## Example 1

INPUT

```
1
2
3
4
5
a
```

OUTPUT

SUM = 15 AVG = 3

## Example 2

INPUT

```
hello
```

OUTPUT

SUM = 0 AVG = 0

## 💡 Tips

TIP 1: Use `Scanner` to read an input from the user.

TIP 2: Use casting when calling the round method since it needs `double` as a parameter.

## 📌 Important Notes

NOTE 1: Use the method `Math.round` to round the calculated average (`double`). The method round returns `long`.

NOTE 2: Be mindful of spaces in the printed message.

NOTE 3: Be mindful of users who may type an invalid input right away (see example above).

NOTE 4: The method `inputThenPrintSumAndAverage` should be defined as `public static` like we have been doing so far in the course.

NOTE 5: Do not add the `main` method to the solution code.


## solution : 

```java


import java.util.Scanner;
import java.text.DecimalFormat;



public class InputCalculator {
    // write code here
    
    public static void inputThenPrintSumAndAverage() {
        
        int sum = 0; 
        int counter = 0; 
        Scanner sc = new Scanner(System.in); 
        
        
        while(true) {
            
            try {
                
                int number = Integer.parseInt(sc.nextLine()); 
                sum += number;
                counter++ ; 
            } catch(NumberFormatException e) {
                break; 
            }
            
            
        }
        
        double avg = sum != 0 ? sum * 1.0 /counter : 0; 
        DecimalFormat df = new DecimalFormat("0.#");

        
        System.out.println("SUM = " + df.format(sum) + " AVG = " + df.format(Math.round(avg))) ; 
        
    }
}
```