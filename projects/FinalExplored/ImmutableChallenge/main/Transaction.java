package main;

public class Transaction {

    private static long lastTransactionId = 1000;

    private int routingNumber;
    private int customerId;
    private long transactionId;
    private double transactionAmount;

    public Transaction(int routingNumber, int customerId, double transactionAmount) {
        this.routingNumber = routingNumber;
        this.customerId = customerId;
        this.transactionAmount = transactionAmount;
        this.transactionId = lastTransactionId++;
    }

    public static long getLastTransactionId() {
        return lastTransactionId;
    }

    public int getRoutingNumber() {
        return routingNumber;
    }

    public int getCustomerId() {
        return customerId;
    }

    public long getTransactionId() {
        return transactionId;
    }

    public double getTransactionAmount() {
        return transactionAmount;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "routingNumber=" + routingNumber +
                ", customerId=" + customerId +
                ", transactionId=" + transactionId +
                ", transactionAmount=" + transactionAmount +
                '}';
    }
}
