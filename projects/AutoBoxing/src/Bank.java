import java.util.ArrayList;

public class Bank {

    private String name;
    private ArrayList<Customer> customers;

    public Bank(String name) {
        this.name = name;
        this.customers = new ArrayList<>();
    }

    public Customer getCustomer(String customerName) {
        for (Customer customer : customers) {
            if(customer.getName().equalsIgnoreCase(customerName)) {
                System.out.println("The customer: " + customerName + " is found in the bank");
                return customer;
            }
        }
        System.out.println("The customer " + customerName + " is not found");
        return null;
    }

    public void addCustomer(Customer customer) {
        if(getCustomer(customer.getName()) == null ) {
            customers.add(customer);
            System.out.println("the customer " + customer.getName() + " is added ");
            return ;
        }
        System.out.println("the customer " + customer.getName() + " already exists ");
    }

    public void addTransaction(Customer customer, Double transaction) {

        customer.addTransaction(transaction);
        System.out.println("Added transaction : " + transaction + " to the customer " + customer.getName());
    }


}
