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

    }
}
