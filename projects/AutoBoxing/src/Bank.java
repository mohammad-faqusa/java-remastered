import java.util.ArrayList;

public class Bank {

    private String name;
    private ArrayList<Branch> branches = new ArrayList<>(100);

    public Bank(String name) {
        this.name = name;
    }

    public boolean addBranch(String branchName) {
        Branch foundBranch = findBranch(branchName);

        if(foundBranch != null ) return false ;

        branches.add(new Branch(branchName));

        return true;

    }

    private Branch findBranch(String branchName) {

        for (Branch branch : branches) {
            if(branch.getName().equals(branchName)) {
                return branch;
            }
        }
        return null;
    }

    public boolean addCustomer(String branchName, String customerName, double initialAmount) {

        Branch branch = findBranch(branchName);
        if (branch != null) {
            return branch.newCustomer(customerName, initialAmount);
        }
        return false;
    }


    public boolean addCustomerTransaction(String branchName, String customerName, double transaction) {
        Branch foundBranch = findBranch(branchName);
        if(foundBranch == null ) return false;

        return foundBranch.addCustomerTransaction(customerName, transaction);

    }

    public boolean listCustomers(String branchName, boolean printTransactions) {

        Branch foundBranch = findBranch(branchName);
        if(foundBranch == null ) return false;

        int customerCounter = 1;
        System.out.println("Customer details for branch " + foundBranch.getName());
        for (Customer customer : foundBranch.getCustomers()) {
            System.out.println("Customer: " + customer.getName()+"[" + customerCounter++ + "]" );
            if(printTransactions) {
                int transactionCount = 1;
                System.out.println("Transactions");
                for (double transaction : customer.getTransactions()) {
                    System.out.printf("[%d] Amount %.2f",transactionCount++, transaction);
                }

            }
        }
        return true;
    }
}
