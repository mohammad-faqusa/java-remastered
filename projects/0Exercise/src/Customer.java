public class Customer {

    private String name;
    private double credits;
    private String email;

    public Customer() {
        this("default name", 0 , "default email ");
    }

    public Customer(String name, String email) {
        this(name, 0 , email);
    }

    public Customer(String name, double credits, String email) {
        this.name = name;
        this.credits = credits;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public double getCredits() {
        return credits;
    }

    public String getEmail() {
        return email;
    }
}
