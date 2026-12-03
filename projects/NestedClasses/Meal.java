public class Meal {

    private double base = 5.0;

    private Burger burger;

    private Item drink;

    private Item side;

    private double conversionRate;


    public Meal() {
        this(1);
    }

    public Meal(double conversionRate) {
        this.conversionRate = conversionRate;
        burger = new Burger("Meat", 10);
        drink = new Item("coke", "drink", 1.5);
        side = new Item("fried", "side", 2.0);
    }

    public double getTotal(){
        double total = conversionRate * (burger.getBasePrice() + drink.price + side.price);
        return total;
    }

    public String toString() {
        return "%s%n%s%n%s%n%26s$%.2f".formatted(burger, drink, side, "Total Due: ", getTotal());
    }

    public void addToppings(String topping1 , String topping2, String topping3) {
        burger.addToppings(topping1, topping2, topping3);
    }

    private class Item {

        private String name;
        private String type;
        private double price;

        public Item(String name, String type, double price) {
            this.name = name;
            this.type = type;
            this.price = price;
        }

        public Item(String name, String type) {
            this.name = name;
            this.type = type;
            this.price = type.equals("burger") ? base : 0;
        }

        @Override
        public String toString() {
            return "%-15s%-15s $%.2f".formatted(name, type, getPrice(price, conversionRate));
        }

        private static double getPrice(double price, double rate) {
            return price * rate;
        }

        private double getBasePrice() {
            return price;
        }

    }

    private class Burger extends Item {



        private Item topping1;
        private Item topping2;
        private Item topping3;

        public Burger(String name, double price) {
            super(name, "burger", price);
        }

        public Burger(String name) {
            super(name, "burger");
        }

        public void addToppings(String topping1, String topping2, String topping3) {

            this.topping1 = new Item(topping1, "topping", addExtraPrice(topping1));
            this.topping2 = new Item(topping1, "topping", addExtraPrice(topping2));
            this.topping3 = new Item(topping1, "topping", addExtraPrice(topping3));
        }

        private double addExtraPrice(String topping) {

            return switch (topping.toLowerCase()) {
                case "tomato" -> 1.0;
                case "cheese" -> 2.0;
                case "mozarella" -> 1.5;
                default -> 0;
            };
        }

        @Override
        public String toString() {
            return "%15s%n%s%n%15s%n%15s%n%15s%n".formatted("Burger:"+ super.price * conversionRate, "-".repeat(30),topping1, topping2, topping3);
        }

        private double getBasePrice() {
            return super.price + topping1.price + topping2.price + topping3.price;
        }
    }
}
