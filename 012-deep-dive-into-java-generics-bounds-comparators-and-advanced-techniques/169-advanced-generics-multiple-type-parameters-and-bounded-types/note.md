## 169 Advanced Generics: Multiple Type Parameters & Bounded Types


### generic classes can be bounded 
class Team <T extends Player> 

- the generic class should implement or extend the Player class or interface 


```java


interface Player {
    
    String name(); 
}

class Team<T extends Player> {
    
}
```

- if you don't specify the upper bound, it consider it as an object class
  - so the solution is use <T extend (class or itnerface)> 

