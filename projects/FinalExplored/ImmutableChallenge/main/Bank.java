package main;

import java.util.Map;

public class Bank {

    private int routingNumber;
    private long lastTransaction  = 1;
    private Map<String, BankCustomer> customers;


    public Bank(int routingNumber, Map<String, BankCustomer> customers) {
        this.routingNumber = routingNumber;
        this.customers = customers;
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


}
