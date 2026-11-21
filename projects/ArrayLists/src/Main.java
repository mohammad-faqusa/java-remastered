import java.util.ArrayList;
import java.util.List;

public class Main {

    record GroceryItem(String name, String type, int count) {

        public GroceryItem(String name) {
            this(name, "DIARY", 1);
        }
    }
    public static void main(String[] args) {

        Object[] groceryArray = new Object[3];
        groceryArray[0] = new GroceryItem("milk");
        groceryArray[1] = new GroceryItem("apples", "PRODUCE", 6);
//        groceryArray[2] = "5 oranges";
        groceryArray[2] = new GroceryItem("eggs", "prodcue", 20);
        // this is more useful for compile checking, the more specific , the more useful

        ArrayList objectList = new ArrayList(); // object class by default
        objectList.add(new GroceryItem("Butter"));
        objectList.add("yogurt");

        ArrayList<GroceryItem> groceryItems = new ArrayList<>();

        groceryItems.add(new GroceryItem("butter"));
        groceryItems.add(new GroceryItem("milk"));
        groceryItems.add(new GroceryItem("orange"));
        System.out.println(groceryItems);

        String[] items = {"apple", "milk", "egg", "botato", "tomato"};
        List<String> list = List.of(items);
        System.out.println(list);
        System.out.println(list.getClass().getName()); // ImmutableCollections$ListN is a nested class ListN
//        list.add("apple"); // exception , because it is immutable

        ArrayList<String> groceries = new ArrayList<>(list);
        groceries.add("yogurt");
        System.out.println(groceries);

        ArrayList<String> nextList = new ArrayList<>(
                List.of("pickles", "mustard", "cheese")
        );
        System.out.println(nextList);
        groceries.addAll(list);
        groceries.addAll(nextList);
        System.out.println(groceries);


//        System.out.println(Arrays.deepToString(groceryArray));

        System.out.println(groceries.get(2));

        System.out.println(groceries.contains("yogurt"));

    }

}
