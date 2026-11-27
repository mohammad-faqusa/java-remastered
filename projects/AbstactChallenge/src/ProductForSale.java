public abstract class ProductForSale {

    private String type;
    private double price;
    private String description;

    public ProductForSale(String type, double price, String description) {
        this.type = type;
        this.price = price;
        this.description = description;
    }

    public ProductForSale(String type, double price) {
        this(type, price, "generally an " + type);
    }


    public double getSalesPrice(int quantity) {

        return quantity * price;
    }

    public void printPricedItem() {
        System.out.printf("20%s:%.2f",type, price);
    }

    public abstract String showDetails();

}

