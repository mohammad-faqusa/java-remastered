## 135 ArrayList Methods (Part 2): Add, Remove, and More

```jshelllanguage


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

        
```