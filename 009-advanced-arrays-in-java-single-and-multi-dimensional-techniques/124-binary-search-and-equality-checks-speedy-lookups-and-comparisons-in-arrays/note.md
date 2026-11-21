## 124 Binary Search & Equality Checks: Speedy Lookups and Comparisons in Arrays

### search

- linear
- interval searching
    - divide the boundaries
    - binary search
        - split into two

### methods

- binary search , static method in Arrays class
- we can use this method, but make sure
    - the array is sorted
    - if there is a duplicate, there's no guarantee which one
    - elements must be comparable

- returns
    - the position of found
    - -1 if not found

```jshelllanguage

    String[] sArray = {"Mohammad", "Ahmad", "Sami", "Ali", "Ehsan"};
    Arrays.sort(sArray);
    System.out.println(Arrays.toString(sArray));
    System.out.println(Arrays.binarySearch(sArray, "Mohammad"));




```

### arrays if equal

```jshelllanguage

    int[] s1 = {1, 2, 3, 4, 5, 6};
    int[] s2 = {1, 2, 3, 4, 5, 6, 0};

    if (Arrays.equals(s1, s2)) {
        System.out.println("the both arrays are equal");
    } else {
        System.out.println("they are not equal");
    }
```