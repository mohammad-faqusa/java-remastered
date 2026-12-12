## 083 Constructors Part 1: Object Initialization

### constructor

- is used in creation of the object

- if there is not constructor
    - default constructor
- if a constructor declared , then the default is not declared

#### the purpose of constructor

- to instailize an object, with the configuration we need
-

```jshelllanguage


    public BankAccount() {
        System.out.println("Empty constructor is called");
    }

    public BankAccount(String number, double balance, String name, String email, String phone) {
        this.number = number;
        this.balance = balance;
        this.name = name;
        this.email = email;
        this.phoneNumber = phone;
    }

```

### calling in main

```jshelllanguage

    import main.BankAccount;BankAccount account1 = new BankAccount("1234", 1000, "mohammad", "mohammadfaqusa9@gmail.com", "0598661281");

```