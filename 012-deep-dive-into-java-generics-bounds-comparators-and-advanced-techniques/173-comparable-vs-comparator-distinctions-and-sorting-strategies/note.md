## 173 Comparable vs. Comparator: Distinctions & Sorting Strategies

### the comparator interface 


```java

public interface Comparator<T> {
    int compare(T o1, T o2); 
}

public interface Comparable<T> {
    
    int compareTo(T o); 
}
```