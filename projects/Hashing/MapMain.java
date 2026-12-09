import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MapMain {

    public static void main(String[] args) {

        List<Contact> phones = ContactData.getData("phone");
        List<Contact> emails = ContactData.getData("email");

        List<Contact> fullList = new ArrayList<>(phones);
        fullList.addAll(emails);

        fullList.forEach(System.out::println);

        Map<String, Contact> contacts = new HashMap<>();
        for (Contact contact : fullList) {
            contacts.put(contact.getName(), contact);
        }
        contacts.forEach((k, v) -> System.out.println("key = " + k + " vaule = " + v));

        Contact defaultContact = new Contact("user" , "user@company.com");

        System.out.println(contacts.getOrDefault("user contact", defaultContact));

        contacts.forEach((k, v) -> System.out.println("key = " + k + " vaule = " + v));


        System.out.println("-------------------------------------------------------");
        contacts.clear();
        for (Contact contact : fullList) {
            Contact duplicate = contacts.put(contact.getName(), contact);
            if(duplicate != null ) {
//                System.out.println("duplicate = " + duplicate);
//                System.out.println("current = " + contact);
                contacts.put(contact.getName(), contact.mergeContact(duplicate));
            }
        }

        contacts.forEach((k, v) -> System.out.println("key = " + k + " vaule = " + v));


        contacts.clear();

        for (Contact contact : fullList) {
            contacts.putIfAbsent(contact.getName(), contact);
        }

        System.out.println("-------------------------------------------------");

        contacts.forEach((k, v) -> System.out.println("key = " + k + " vaule = " + v));


        contacts.clear();

        fullList.forEach( c -> {
            contacts.merge(c.getName(), c, (previous , current ) ->  {

                Contact merged = previous.mergeContact(current);
                System.out.println("merging the previous : " + previous +  " to current : " + current);
                return merged;
            });
        });

        contacts.forEach((k, v) -> System.out.println("key = " + k + " vaule = " + v));


        System.out.println("---------------------------------");
//        contacts.compute("Mohammad Faqusa", (k, v) -> null);

        contacts.forEach((k, v) -> System.out.println("key = " + k + " vaule = " + v));

        contacts.replace("Mohammad Faqusa", new Contact("Ahmad Faqusa"));

        System.out.println("---------------------------------------------");

        contacts.forEach((k, v) -> System.out.println("key = " + k + " vaule = " + v));


        contacts.remove("Mohammad Faqusa");
        contacts.forEach((k, v) -> System.out.println("key = " + k + " vaule = " + v));


    }
}
