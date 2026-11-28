## 168 Refining Generic Classes: Polymorphism & Type Safety

### code solutions 
1. dublicate the code 

- baseball team - baseball player 
- football team - football player 

2. use player interface to support different types of players 
- player 
  - football player 
  - baseball player 
- team

### records 
- records can implement interfaces but can't extend classes 

### generic type parameters 
```jshelllanguage

public class Team<T1, T2, T3 > {
    
}

public class Team<T, S, U> {
    
}
```

#### a few letters are reserved for special use cases 
- E , for element (used extensively by the java collections framework) 
- k , for key (used for mapped types) 
- N , for number 
- T , for type 
- V , for Value 
- S, U, V etc. for 2nd, 3rd, 4th types. 

