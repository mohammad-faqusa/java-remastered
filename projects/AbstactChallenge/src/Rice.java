public class Rice extends ProductForSale {

    public Rice(String type, double price, String description) {
        super(type, price, description);
    }

    @Override
    public String showDetails() {
        return "egyption rice";
    }
}
