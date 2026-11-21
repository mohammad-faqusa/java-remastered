## Coding Exercise 043: Reverse an Array: Mastering In-Place Swaps for Efficient Reordering

```java

import java.util.Arrays;

public class ReverseArray {
    // write code here

    private static void reverse(int[] arr) {

        System.out.println("Array = " + Arrays.toString(arr));

        for (int i = 0, j = arr.length - 1; i < arr.length / 2; i++, j--) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }

        System.out.println("Reversed array = " + Arrays.toString(arr));
    }
}

```