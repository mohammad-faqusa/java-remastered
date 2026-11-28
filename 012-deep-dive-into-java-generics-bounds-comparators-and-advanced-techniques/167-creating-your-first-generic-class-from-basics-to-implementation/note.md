## 167 Creating Your First Generic Class: From Basics to Implementation

### what are generics 
- gava support generic types, such as classes, records, and interfaces 
- it also support generic methods 

### declaring a regular class and ageneric class 

```java

class ITellYou {
    private String field; 
}


class YouTellMe<T> {
    private T field; 
}

```

- a variable decleration in a generic arraylist class 

```jshelllanguage

ArrayList<String> listOfString; 
```

