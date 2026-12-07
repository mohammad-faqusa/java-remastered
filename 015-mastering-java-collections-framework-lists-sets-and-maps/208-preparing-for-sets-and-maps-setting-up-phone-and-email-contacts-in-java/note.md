## 208 Preparing for Sets and Maps: Setting Up Phone and Email Contacts in Java

### the stup 
- hashsets as fields 
- scanner 
- we will cover reading form files 

### contact

```java

import java.util.HashSet;

public class Concat {

    String name;
    Set<String> emails = new HashSet<>(); 
    Set<String> phones = new HashSet<>(); 
    
    // constructors 
    //name
    // name , email 
    // name , long phone 
    // name , email, long phone 
    
    // methods 
    //getName()
    //toString
    //Contact mergeontactData(Contact contact) 
    
}
```

- transform a phone number to format (123) 456-7890
- add transformed phoen to the set 

- create a method getData , takes a String type (either "phone" or "email" ) , and return a list of concat 

