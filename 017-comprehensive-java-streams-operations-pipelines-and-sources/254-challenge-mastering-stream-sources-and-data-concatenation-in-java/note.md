## 254 Challenge: Mastering Stream Sources and Data Concatenation in Java

### the stream soruce challenge 
- generate ball labels as 5 different streams 
- assign each to a var 
- concatenate the five streams together 
- apply the terminal operation forEach 
- should be printed in order 
  - b1-15
  - i16-i30
  - ...


- map intermediate operation, takes a function 
  - so you can return different typs

```java

import java.util.stream.Stream;

public class MainChallenge {

    public static void main(String[] args) {

        Stream.range(1,75)

    }

}
```