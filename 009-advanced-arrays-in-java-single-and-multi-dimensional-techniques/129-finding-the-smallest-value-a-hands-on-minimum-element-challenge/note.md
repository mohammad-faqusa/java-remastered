## 129 Finding the Smallest Value: A Hands-On Minimum Element Challenge

### challenge 
- read integers 
  - comma delimited list of numbers 
  - then returns and array 
  - print the elements 
- find min 


```java

import java.util.Scanner;

public class Main {

    public static void main(String... args) {

        int[] numbers = readIntegers();

        printIntegers(numbers);
    }

    private static void printText(String... textList) {
        for(String t : textList) {
            System.out.println(t);
        }
    }

    private static int[] readIntegers() {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the numbers delimited by ,");
        String line = sc.nextLine();

        String[] numbersStr = line.split(",");
        int[] numbersInt = new int[numbersStr.length];
        for (int i = 0; i < numbersInt.length; i++) {
            numbersInt[i] = Integer.parseInt(numbersStr[i]);
        }
        return numbersInt;
    }

    public static void printIntegers(int[] numbers) {

        int min = Integer.MAX_VALUE;
        String[] strNubers = new String[numbers.length];
        for (int i = 0; i < strNubers.length; i++) {
            if(min > numbers[i]) min = numbers[i];
            strNubers[i] = "" + numbers[i];
        }
        System.out.println(String.join(",", strNubers));
        System.out.println("the min is " + min);
    }
}



```