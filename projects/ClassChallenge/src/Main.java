
public class Main {

    public static void main(String[] args) {


        BankAccount account = new BankAccount();

        BankAccount account1 = new BankAccount("1234",1000, "mohammad", "mohammadfaqusa9@gmail.com", "0598661281"  );


        account.deposit(5000) ;
        account.withdraw(50);

        BankAccount timsAccount = new BankAccount("mohammad", "m@olcom", "2342325");
        System.out.println("Account no " + timsAccount.getNumber() + "; name + " + timsAccount.getName());

    }
}