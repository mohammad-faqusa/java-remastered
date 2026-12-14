package main;

import java.util.ArrayList;
import java.util.List;

public class BankCustomer {

    private static int lastCustomerId = 100000;

    private final String name;
    private final int customerId;
    private final List<BankAccount> accounts = new ArrayList<>();


    public BankCustomer(String name, double checkingAmount, double savingsAmount) {
        this.name = name;
        this.customerId = lastCustomerId++;
        accounts.add(new BankAccount(BankAccount.AccountType.CHECKING, checkingAmount));
        accounts.add(new BankAccount(BankAccount.AccountType.SAVING, savingsAmount));
    }

    public String getName() {
        return name;
    }

    public int getCustomerId() {
        return customerId;
    }

    public List<BankAccount> getAccounts() {
        return List.copyOf(accounts);
    }

    public BankAccount getAccount(BankAccount.AccountType type) {

        for (BankAccount account : accounts) {
            if(account.getAccountType() == type) {
                return account;
            }
        }

        return null;
    }

    @Override
    public String toString() {
        return "BankCustomer{" +
                "name='" + name + '\'' +
                ", id=" + customerId +
                ", accounts=" + accounts +
                '}';
    }
}
