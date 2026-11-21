## 130 Reversing Arrays In-Place: Hands-On Practice with Swapping Elements

```java

import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        int[] numbers = {1,2,3,4,5,6,7,8};
        System.out.println(Arrays.toString(numbers));
        reverseArray(numbers);
        System.out.println(Arrays.toString(numbers));
    }

    public static void reverseArray(int[] arr) {

        for (int i = 0, j=arr.length - 1; i < arr.length/2 ; i++, j--) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
    }
    
    public static int[] reverseCopy(int[] arr) {
        
        int[] reversedArray = new int[arr.length]; 
        int maxIndex = arr.length - 1; 
        
        for(int i : arr) {
            reversedArray[maxIndex--] = i; 
        }
        
        return reversedArray; 
    }
}


```