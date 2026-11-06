## 085 Constructor Challenge: Building Customer Data


### construcor challnge 
- create  new class Customer 
  - fields 
    - name 
    - credit limit 
    - email address 
  - getters only 
  - create 3 consturctors 
    - all fields 
    - no args, call the parametered constructor 
    - name and email 

## solution 

```java

public class Customer {

    private String name;
    private double credits;
    private String email;

    public Customer() {
        this("default name", 0 , "default email ");
    }

    public Customer(String name, String email) {
        this(name, 0 , email);
    }

    public Customer(String name, double credits, String email) {
        this.name = name;
        this.credits = credits;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public double getCredits() {
        return credits;
    }

    public String getEmail() {
        return email;
    }
}



```

```java

public class Main {
    
    Customer customer1 = new Customer(); 
    
    Customer mohammad = new Customer("mohammad" , 1000 , "m@f.com"); 
}


```
