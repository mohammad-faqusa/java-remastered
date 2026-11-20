public class DeluxBurger extends Burger{

    private Item delux1;
    private Item delux2;


    public DeluxBurger(String name, double price) {
        super(name, price);
    }

    @Override
    public double getAdjustedPrice() {
        return super.getAdjustedPrice();
    }

    @Override
    public double getExtraPrice(String topping) {
        return 0;
    }

    @Override
    public void printItemizedList() {
        super.printItemizedList();
        if(delux1 != null) {
            delux1.printItem();
        }
        if(delux2 != null ) {
            delux2.printItem();
        }
    }

    @Override
    public void printItem() {
        printItem("regular burger", getBasePrice());
        printItemizedList();
        System.out.println("-".repeat(30));
        printItem(getName(), getAdjustedPrice());
    }

    public void addToppings(String extra1, String extra2, String extra3,
                            String extra4, String extra5) {
        super.addToppings(extra1, extra2, extra3);
        this.delux1 = new Item("topping", extra4, getExtraPrice(extra4));
        this.delux2 = new Item("topping", extra5, getExtraPrice(extra5));
    }



}
