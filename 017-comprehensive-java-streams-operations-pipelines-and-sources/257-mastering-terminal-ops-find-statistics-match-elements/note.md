## 257 Mastering Terminal Ops: Find Statistics, Match Elements

### temrainla operatiosn 

- matching and searchign : 
  - allmatch
  - anymatch 
  - findany 
  - findfirst 
  - nonematch 

- transformation and type reuctions 
  - collect 
  - reduce 
  - toArray 
  - toList 

- statistical (numberic) reductions 
  - average
  - count 
  - max
  - min 
  - sum 
  - summaryStatistics 

- processing 
  - foreach 
  - foreachordered 



### reduction operaitons 

```jshelllanguage

        var result = IntStream
                .iterate(0 , i -> i <= 1000, i -> i + 10)
                .summaryStatistics();

        System.out.println("Result = " + result);

        
        
```


```jshelllanguage


        var leapData = IntStream
                .iterate(2000 , i -> i < 2025, i -> i + 1)
                .filter(i -> i % 4 == 0)
                .peek(System.out::println)
                .summaryStatistics();

        System.out.println("leap = " + leapData);
        
        
```



### mathcing elements 

- allmatch 
- anymatch 
- nonematch