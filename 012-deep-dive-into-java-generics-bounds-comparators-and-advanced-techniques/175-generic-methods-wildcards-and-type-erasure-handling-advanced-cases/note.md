## 175 Generic Methods, Wildcards & Type Erasure: Handling Advanced Cases

- a generic method can be used for static meothods on a generic class, because static methods can't use class type parameters 
- a generic method can be used on a non-generic class, to enforce type rules on a specific method 

### the wild card ? 

- unbounded 
  - list<?> 
- upper bound 
  - list<? extends Student> 
- lower bound 
  - List<? super LPAStudent> 

### TYPE ENSURE 
- COMPILER transfomrs a generic class into typed class, means the byte code or class file contains no type parameters 
- the type parameter gets replaced with either the type object, of no upper bound was specified , or the upper bound type itself 



```jshelllanguage

public class QueryList <T extends Student & QueryItem> {

    
```
- must extend the class student and implement the queryItem interface 

```jshelllanguage

public class QueryList <T extends Student & QueryItem & Comparable<Student>> {

    
```
