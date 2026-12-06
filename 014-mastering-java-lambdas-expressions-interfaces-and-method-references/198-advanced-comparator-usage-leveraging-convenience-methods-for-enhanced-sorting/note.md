## 198 Advanced Comparator Usage: Leveraging Convenience Methods for Enhanced Sorting

|category interface   |convenience method    |notes <br/>   |
|---|---|---|
|funciton   |funciton.addthen(function2)   |not implemented on IntFunction, DoubleFunction, LongFunction   |
|Function   |function1.compose(funciton2)   |only implemented on Function and unary operator    |
|consumer   |consumer1.andthen(consumer2)   |   |
|predicate   |and   |   |
|predicate   |or, negate    |   |   



### comparator addtional helper methdos 

|type of method    |methdo signature    |
|---|---|
|static    |comparator comparing(funciton keyextractor)   |
|static    |comparator naturalOrder()   |
|static    |comparator reverseOrder()   |
|default    |comparator thenComparing(Comparator other)   |
|default   |comparator thencomparing(function keyExtractor)   |
|default    |Comparator reversed()   |


