package main;

import java.util.HashMap;
import java.util.Map;

public class Bank {

    private int routingNumber;
    private long lastTransaction  = 1;
    private Map<String, BankCustomer> customers = new HashMap<>();


    public Bank(int routingNumber) {
        this.routingNumber = routingNumber;
    }



    public int getRoutingNumber() {
        return routingNumber;
    }

    public long getLastTransaction() {
        return lastTransaction;
    }

    public Map<String, BankCustomer> getCustomers() {
        return customers;
    }

    public BankCustomer getCustomer(String id) {
        return customers.get(id);
    }

    public void addCustomer(String name, double checkingInitialDeposit, double savingsIntialDeposit) {

        customers.put(name, new BankCustomer(name, checkingInitialDeposit, savingsIntialDeposit));
    }

    public void doTransaction(String customerName, BankAccount.AccountType type,  double amount) {

        BankCustomer customer = customers.get(customerName);
        BankAccount account = customer.getAccount(type);
        account.commitTransaction(routingNumber, lastTransaction++, customer.getCustomerId() + "", amount);
    }


}
