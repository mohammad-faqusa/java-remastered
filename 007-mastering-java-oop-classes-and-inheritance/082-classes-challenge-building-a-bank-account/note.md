## 082 Classes Challenge: Building a Bank Account

### task

- create new class bankaccount
- create fields
    - number
    - balance
    - name
    - email
    - phonenumber
- getters and setters
- additional methods
    - depositing funds
    - withdrawign

as typed in

[the project](projects/ClassChallenge/src/BankAccount.java);

```java

public class BankAccount {

    private int number;
    private double balance;
    private String name;
    private String email;
    private String phoneNumber;

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public boolean deposit(double amount) {
        if (amount < 0) {
            System.out.println("cannot deposite negative amounts");
            return false;
        }

        balance += amount;
        System.out.println("dep");
    }

    public boolean withdraw(double amount) {
        if (amount < 0 || amount > balance) {
            return false;
        }

        this.balance -= amount;

        return true;
    }
}


```

### it is always tedious to use settors to initialize the attributes

```jshelllanguage


    account.setNumber(12314);
    account.setBalance(1000);
    account.setName("Mohammad");
        
```
- there is another way 
