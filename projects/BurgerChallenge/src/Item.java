public class Item {

    private String type;
    private String name;
    private double price;
    private String size = "MED";

    public Item(String type, String name, double price) {
        this.type = type;
        this.name = name;
        this.price = price;
    }

    String getName() {
        if(type.equalsIgnoreCase("side") || type.equalsIgnoreCase("drink")) {
            return size + " " + name;
        }
        return name;
    }

    public double getBasePrice() {
        return price;
    }

    public double getAdjustedPrice() {
        return switch (size.toLowerCase()) {
            case "large" -> getBasePrice() + 1;
            case "small" -> getBasePrice() - 0.5;
            default -> getBasePrice();
        };
    }

    public void setSize(String size) {
        this.size = size;
    }

    public static void printItem(String name, double price) {
        System.out.printf("%20s:%6.2f%n", name, price);
    }

    public void printItem() {
        printItem(getName(), getAdjustedPrice());

    }


}