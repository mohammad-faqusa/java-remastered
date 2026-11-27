public class Milk extends ProductForSale {

    public Milk(String type, double price, String description) {
        super(type, price, description);
    }

    @Override
    public String showDetails() {
        return "milk from cows";
    }
}
