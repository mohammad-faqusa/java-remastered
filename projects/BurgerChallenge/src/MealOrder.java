public class MealOrder {

    private Burger burger;
    private Item drink;
    private Item side;

    public MealOrder(String burger, String drink, String side) {

        if(burger.equalsIgnoreCase("delux")) {
            this.burger = new DeluxBurger("delux", 8.5);
        } else {
            this.burger = new Burger(burger, 7);
        }

        this.drink = new Item("drink", drink, 2);
        this.side = new Item("side", side, 2);
    }

    public MealOrder() {

        this.burger = new Burger("normal", 7);
        this.drink = new Item("drink", "coke", 2);
        this.side = new Item("side", "fries", 2);
    }

    public void printItemizedList() {
        burger.printItem();
        if(burger instanceof DeluxBurger) {
            Item.printItem(drink.getName(), 0);
            Item.printItem(side.getName(), 0);
        } else {
            drink.printItem();
            side.printItem();
        }
        System.out.println("-".repeat(30));
        Item.printItem("Total price", getAdjustedPrice());
    }

    public double getAdjustedPrice() {
        return burger.getAdjustedPrice() + drink.getAdjustedPrice() + side.getAdjustedPrice();
    }

    public void addBurgerToppings(String extra1, String extra2, String extra3) {
        burger.addToppings(extra1, extra2, extra3);
    }

    public void addBurgerToppings(String extra1, String extra2, String extra3, String extra4, String extra5) {
        if(burger instanceof DeluxBurger dx) {
            dx.addToppings(extra1, extra2, extra3, extra4, extra5);
        } else {
            burger.addToppings(extra1,extra2,extra3);
        }
    }

}
