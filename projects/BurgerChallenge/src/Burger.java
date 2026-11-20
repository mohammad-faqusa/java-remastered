public class Burger extends Item{

    private Item extra1;
    private Item extra2;
    private Item extra3;

    public Burger(String name, double price) {
        super("Burger", name, price);
    }

    @Override
    String getName() {
        return super.getName() + " Burger";
    }

    @Override
    public double getAdjustedPrice() {
        return super.getAdjustedPrice() +
                (extra1 == null ? 0 : extra1.getAdjustedPrice()) +
                (extra2 == null ? 0 : extra2.getAdjustedPrice()) +
                (extra3 == null ? 0 : extra3.getAdjustedPrice());
    }

    public void printItemizedList() {
        if(extra1 != null) {
            extra1.printItem();
        }
        if(extra2 != null) {
            extra2.printItem();
        }
        if(extra3 != null) {
            extra3.printItem();
        }
    }

    @Override
    public void printItem() {
        printItem("regular burger :", getBasePrice());
        printItemizedList();
        System.out.println("-".repeat(30));
        super.printItem();
    }

    public void addToppings(String extra1, String extra2, String extra3) {
        this.extra1 = new Item("topping", extra1, getExtraPrice(extra1));
        this.extra2 = new Item("topping", extra2, getExtraPrice(extra2));
        this.extra3 = new Item("topping", extra3, getExtraPrice(extra3));

    }

    public double getExtraPrice(String topping) {
        return switch (topping.toLowerCase()) {
            case "avocado", "cheese", "lazania" -> 1;
            case "marshmello" , "egg" -> 1.5;
            default -> 0;
        };
    }

}
