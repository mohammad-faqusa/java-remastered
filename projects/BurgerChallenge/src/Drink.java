public class Drink extends Item{

    private String type;

    public Drink(String description, String size, double price, String type) {
        super(description, size, price);
        this.type = type;
    }
}
