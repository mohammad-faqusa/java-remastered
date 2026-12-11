import java.util.*;

public class MapViewsMain {

    public static void main(String[] args) {

        Map<String, Contact> contacts = new HashMap<>();
        ContactData.getData("phone").forEach(c -> {
            contacts.put(c.getName(), c);
        });
        ContactData.getData("email").forEach(c -> {
            contacts.put(c.getName(), c);
        });

        Set<String> keysView = contacts.keySet();
        System.out.println(keysView);

        Set<String> copyOfKeys = new TreeSet<>(contacts.keySet());
        System.out.println(copyOfKeys);

        if(contacts.containsKey("Mohammad Faqusa")) {
            System.out.println("Mohammad faqusa and I go way back, so of course I have info");
        }

        keysView.remove("Mohammad Faqusa");
        System.out.println("this is key views : " + keysView);
        System.out.println("this is the tree set : " + copyOfKeys);
        System.out.println("this is the original map : " + contacts);

        System.out.println("_------------------------------------------------------");

        copyOfKeys.remove("Musa Ali");
        System.out.println("this is key views : " + keysView);
        System.out.println("this is the tree set : " + copyOfKeys);
        System.out.println("this is the original map : " + contacts);

        // so make sure to not pass the key set to a new constructor

        System.out.println("_------------------------------------------------------");

        keysView.retainAll(List.of("Musa Ali", "Ali Drabea", "Khaled Faqusa"));
        System.out.println("this is key views : " + keysView);
        System.out.println("this is the tree set : " + copyOfKeys);
        System.out.println("this is the original map : " + contacts);

        System.out.println("_------------------------------------------------------");


        keysView.clear();
        System.out.println(contacts); // empty map

        System.out.println("_------------------------------------------------------");

//        keysView.add("Mohammad Faqusa"); // exception
//        System.out.println(contacts);


        ContactData.getData("phone").forEach(c -> {
            contacts.put(c.getName(), c);
        });
        ContactData.getData("email").forEach(c -> {
            contacts.put(c.getName(), c);
        });
        System.out.println("_------------------------------------------------------");



        System.out.println(keysView);

        System.out.println("_------------------------------------------------------");


        var values = contacts.values();
        values.forEach(System.out::println);
        values.retainAll(ContactData.getData("email"));

        System.out.println("_------------------------------------------------------");
        System.out.println(keysView);

        System.out.println("_------------------------------------------------------");
        List<Contact> list = new ArrayList<>(values);
        list.sort(Comparator.comparing(Contact::getNameLastFirst));
        list.forEach(c -> System.out.println(
                c.getNameLastFirst() + ": " + c
        ));


        System.out.println("--------------------------");
        Contact first = list.get(0);
        System.out.println("the first element is : " + first + " and the lsat name format : " + first.getNameLastFirst());
        contacts.put(first.getNameLastFirst(), first);
        System.out.println("--------------------------");

        values.forEach(System.out::println);
        System.out.println("--------------------------");
        contacts.keySet().forEach(System.out::println);


        System.out.println("--------------------------");

        HashSet<Contact> set = new HashSet<>(values);
        set.forEach(System.out::println);

        System.out.println("--------------------------");
        if(set.size() < values.size()) {
            System.out.println("there are duplicates");
        }

        var noseSet = contacts.entrySet();
        for (Map.Entry<String, Contact> node : noseSet) {
            System.out.println(node.getClass().getName());
            if(!node.getKey().equalsIgnoreCase(node.getValue().getName())) {
                System.out.println(node.getClass().getName());
                System.out.println("key doesn't match name : " + node.getKey() + ": " + node.getValue());
            }
        }







    }

}
