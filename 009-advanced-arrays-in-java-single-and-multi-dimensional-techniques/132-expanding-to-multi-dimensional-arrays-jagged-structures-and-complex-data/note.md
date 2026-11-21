## 132 Expanding to Multi-dimensional Arrays: Jagged Structures and Complex Data

```java

import java.util.Arrays;

public class Main {

    public static void main(String[] args) {
        int[][] array2 = new int[4][4];
        System.out.println(Arrays.toString(array2));
        System.out.println("array.length = " + array2.length);
        System.out.println("array to string : " + Arrays.toString(array2));

        for (int[] outer : array2) {
            for (int el : outer) {
                System.out.print(el + " ");
            }
            System.out.println("");
        }

        System.out.println();
        System.out.println();
        System.out.println();

        for (var outer : array2) {
            for (var el : outer) {
                System.out.print(el + " ");
            }
            System.out.println("");
        }


        System.out.println(Arrays.deepToString(array2));


    }

}



```

```jshelllanguage


    Object[] arrObj = new Object[3];

    arrObj[0] = new int[]{1, 2, 3, 4, 5};
    arrObj[1] = new String[]{"mohammad", "khaled", "hasan", "faqusa"};
    arrObj[2] = new int[][]{{123, 23, 345, 123}, {123, 434, 5656, 323}};

    System.out.println(Arrays.deepToString(arrObj));

        
```