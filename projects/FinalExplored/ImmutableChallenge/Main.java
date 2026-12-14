import main.Bank;
import main.BankAccount;
import main.BankCustomer;

import java.util.List;

public class Main {

    public static void main(String[] args) {

//        BankAccount account = new BankAccount(BankAccount.AccountType.CHECKING, 500);
//        System.out.println(account);

        BankCustomer mohammad = new BankCustomer("mohammad", 100, 200);

        System.out.println(mohammad);

        List<BankAccount> accounts = mohammad.getAccounts();
        accounts.clear();

        System.out.println(mohammad);

        accounts.add(new BankAccount(BankAccount.AccountType.SAVING, 150000));

        System.out.println(mohammad);

        Bank bank = new Bank(2342342);
        bank.addCustomer("Mohammad", 500.00, 1000.00);


        bank.doTransaction("Mohammad", BankAccount.AccountType.SAVING, 100);


    }
}
