## 125 Descending Sort Challenge: Building Your Array Skills with Real Data

### the array challenge

- sort in descending order
- steps
    - create array with random integers
    - print before sorted
    - print after sorted

```jshelllanguage



    public static int[] getRandomArray(int len) {
        Random random = new Random();
        int[] newInt = new int[len];

        for (int i = 0; i < len; i++) {
            newInt[i] = random.nextInt(100);
        }

        return newInt;
    }
```