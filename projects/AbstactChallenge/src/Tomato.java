public class Tomato extends ProductForSale {

    public Tomato(String type, double price, String description) {
        super(type, price, description);
    }

    @Override
    public String showDetails() {
        return "local tomato";
    }
}
