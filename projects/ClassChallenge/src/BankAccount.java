public class BankAccount {

    private String number;
    private double balance;
    private String name;
    private String email;
    private String phoneNumber;

    public BankAccount() {
        this("2342", 2.50, "default name" , "default address", "default phone");
        System.out.println("Empty constructor is called");

    }

    public BankAccount(String name, String email, String phoneNumber) {
        this("99999", 199, name, email, phoneNumber);
    }

    public BankAccount(String number, double balance, String name, String email, String phone) {
        this.number = number;
        this.balance = balance;
        this.name = name;
        this.email = email;
        this.phoneNumber = phone;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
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
        if(amount < 0) {
            System.out.println("cannot deposite negative amounts");
            return false;
        }

        balance += amount;
        System.out.println("deposited amount of  " + amount + " so the balance is " + balance);
        return true;
    }

    public boolean withdraw(double amount) {
        if(amount < 0 || amount > balance) {
            System.out.println("insuffisient funds! ");
            return false;
        }

        this.balance -= amount;

        System.out.println("the balance is : " + balance + " after withdrawing : " + amount );

        return true;
    }
}


