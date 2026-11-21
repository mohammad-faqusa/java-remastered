## 125 Descending Sort Challenge: Building Your Array Skills with Real Data

### the array challenge

- sort in descending order
- steps
    - create array with random integers
    - print before sorted
    - print after sorted

```jshelllanguage


    int[] descArray = getRandomArray(10);
    int[] sortedDescArray = sortIntegers(descArray);
    System.out.println(Arrays.toString(descArray));
    System.out.println(Arrays.toString(sortedDescArray));



    public static int[] getRandomArray(int len) {
        Random random = new Random();
        int[] newInt = new int[len];

        for (int i = 0; i < len; i++) {
            newInt[i] = random.nextInt(100);
        }

        return newInt;
    }

    private static int[] sortIntegers(int[] arr) {

        System.out.println("the length is : " + arr.length);
        int[] sortedArr = Arrays.copyOf(arr, arr.length);

        boolean flag = true;
        int temp;

        while (flag) {
            flag = false;

            for (int i = 0; i < sortedArr.length - 1; i++) {

                if (sortedArr[i] < sortedArr[i + 1]) {
                    temp = sortedArr[i];
                    sortedArr[i] = sortedArr[i + 1];
                    sortedArr[i + 1] = temp;
                    flag = true;
                }
            }
        }
        return sortedArr;
    }

```

