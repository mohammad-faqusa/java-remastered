## 137 Arrays vs. ArrayLists: A Practical Comparison

| feature                        | array                           | arraylist                                               |
|--------------------------------|---------------------------------|---------------------------------------------------------|
| primitive types supported      | yes                             | no                                                      |
| indexed                        | yes                             | yes                                                     |
| ordered by index               | yes                             | yes                                                     |
| duplicates allowed             | yes                             | yes                                                     |
| nulls allowed                  | yes, for non-primitive types    | yes                                                     |
| resizable                      | no                              | yes                                                     |
| mutable                        | yes                             | yes                                                     |
| inherits from java.util.Object | yes                             | yes                                                     |
| implements List interface      | No                              | Yes                                                     |
| length                         | int elementCount = array.length | arrayList.size()                                        |
| set an element                 | arrays[0] = "one"               | arrayList.set(0, "one")                                 |
| get an element                 | arrays[0]                       | arrayList.get(0)                                        |
| search                         | binarySearch(array,element)     | contains, containsAll, indexOf, lastIndexOf()           |
| sort                           | Arrays.sort()                   | arrayList.sort(Comparator.naturalOrder or reverseOrder) |

#### arrays as array list

```jshelllanguage


import java.util.Arrays;
    String[] originalArray = new String[]{"mohammad", "khaled", "faqusa"};
    var originalList = Arrays.asList(originalArray)
```


### initialization

```jshelllanguage

import java.util.ArrayList;

    String[] arr = new String[4];
    ArrayList < String > arrList = new ArrayList<>()

    String[] arr = new String[]{"mohammad", "khaled", "hasan"};
    ArrayList<String> arrList = new ArrayList<>(List.of("first", "second", "third"))

```

