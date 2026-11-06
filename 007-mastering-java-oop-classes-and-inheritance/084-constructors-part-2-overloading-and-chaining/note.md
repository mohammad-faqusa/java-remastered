## 084 Constructors Part 2: Overloading and Chaining

### constructor chaining

- one constuctor is callign another
- this ()

### example

- use defualt constructor to call the parametered constructor

```jshelllanguage

    public BankAccount() {
        this("2342", 2.50, "default name", "default address", "default phone");
        System.out.println("Empty constructor is called");

    }

    public BankAccount(String number, double balance, String name, String email, String phone) {
        this.number = number;
        this.balance = balance;
        this.name = name;
        this.email = email;
        this.phoneNumber = phone;
    }

    public BankAccount(String name, String email, String phoneNumber) {
        this("99999", 199, name, email, phoneNumber);
    }
```


### rule 
- don't call a setter method in a constructor 
  - it may cause unexpected behaviour in cases of overriding methods 
- but it is safe to use when 
  - final setter 
  - private helper method 
  - setter in a final class 

### generating constructor form shortcut key 
- alt + insert 
