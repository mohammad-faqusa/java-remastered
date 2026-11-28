## 172 Comparable Revisited: Sorting Objects by Natural Order

### interfaces used for sorting 
- Comparable 
- for an array , we can simply use Arrays.sort  
  - but the elements of the array needs to implement comparable 
  - list String or primitive wrapper classes are sortable  


### Comparable interface in java 

```java
public interface Comparable<T> {
    
    int compareTo(T o); 
}
```

- returns 0 or negative or positive 

### lets create a new project 
- comparing 