public class Main {

    public static void main(String[] args) {

        Item coke = new Item("drink", "coke", 2);
        coke.printItem();
        coke.setSize("large");
        coke.printItem();
        System.out.println("-".repeat(30));

        Burger burger = new Burger("regular", 7);
        burger.addToppings("avocado", "lazania", "marshmello");
        burger.printItem();

        System.out.println("_".repeat(30));
        MealOrder meal = new MealOrder();

        meal.addBurgerToppings("avocado", "lazania", "marshmello");
        meal.printItemizedList();

        System.out.println();
        System.out.println();
        System.out.println();


        MealOrder mealDelux = new MealOrder("delux", "coke", "fries");
        mealDelux.addBurgerToppings("avocado", "cheese", "marshmello", "lazania", "mozarella");
        mealDelux.printItemizedList();

        System.out.println();
        System.out.println();
        System.out.println();

        MealOrder order2 = new MealOrder();
        order2.addBurgerToppings("avocado", "lazania", "marshmello");
        order2.printItemizedList();

    }
}
