package main;

import java.util.HashMap;
import java.util.Map;

public class BankAccount {


    public enum AccountType{CHECKING, SAVING}

    private final AccountType accountType;
    private double balance;
    private Map<Long, Transaction> transactions = new HashMap<>();

    public BankAccount(AccountType accountType, double balance) {
        this.accountType = accountType;
        this.balance = balance;
    }

    public AccountType getAccountType() {
        return accountType;
    }

    public double getBalance() {
        return balance;
    }

    public Map<Long, Transaction> getTransactions() {
         return Map.copyOf(transactions);
    }

    public void commitTransaction(int routingNumber, long transactionId, String customerId, double amount) {

        balance += amount;
         transactions.put(transactionId, new Transaction(routingNumber, Integer.parseInt(customerId), amount));
        System.out.println("commiting the transaction : " + transactions.get(transactionId));

    }


    @Override
    public String toString() {
        return "BankAccount{" +
                "accountType=" + accountType +
                ", balance=" + balance +
                '}';
    }
}
