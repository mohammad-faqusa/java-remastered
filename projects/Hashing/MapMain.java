import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MapMain {

    public static void main(String[] args) {


        List<Contact> phones = ContactData.getData("phone");
        List<Contact> emails = ContactData.getData("email");

        List<Contact> fulllist = new ArrayList<>(phones);
        fulllist.addAll(emails);

        fulllist.forEach(System.out::println);
        System.out.println("--------------------------------------------");

        Map<String, Contact> contacts = new HashMap<>();


        for (Contact contact : fulllist) {
            contacts.put(contact.getName(), contact);
        }

        contacts.forEach((k, v) -> {
            System.out.println("key = " + k + " value : " + v);
        });

        System.out.println("------------------------------------");
        System.out.println(contacts.get("Mohammad Faqusa"));
        System.out.println(contacts.get("Mohammad Faqus"));
        System.out.println("------------------------------------");

        Contact defaultContact = new Contact("default user");
        contacts.getOrDefault("sami drabea", defaultContact);

        System.out.println("------------------------------------------");
        contacts.clear();

        for (Contact contact : fulllist) {
            Contact duplicate = contacts.put(contact.getName(), contact);
            if (duplicate != null) {
//                System.out.println("duplicate = " + duplicate);
//                System.out.println("current = " + contact);

                contacts.put(contact.getName(), contact.mergeContact(duplicate));
            }
        }

        printMap(contacts);


        contacts.clear();

        fulllist.forEach(c -> contacts.putIfAbsent(c.getName(), c));


        printMap(contacts);

        contacts.clear();
        for (Contact contact : fulllist) {
            Contact duplicate = contacts.putIfAbsent(contact.getName(), contact);
            if (duplicate != null) {
                contacts.put(contact.getName(), contact.mergeContact(duplicate));
            }
        }

        printMap(contacts);

        contacts.clear();
        fulllist.forEach(contact -> {
            contacts.merge(contact.getName(), contact, (previous, current) -> {
                System.out.println("prev : " + previous + " : current " + current);
                Contact merged = previous.mergeContact(current);
                System.out.println("merged : " + merged);
                return merged;
            });
        });

        printMap(contacts);


        String[] newNames = new String[]{"Daffy duck", "Dasiy duck", "Scrooge McDuck", "Mohammad Faqusa"};

        for (String newName : newNames) {
//            contacts.computeIfAbsent(newName, (k) -> new Contact(k));
            contacts.computeIfPresent(newName, (k, v) -> {
                v.addEmail("mohammadfaqusa");
                return v;
//            contacts.compute(newName, (k,v) -> new Contact(k));
            });
        }

        printMap(contacts);
        printDashes();

        contacts.replaceAll((k, v) -> {
            String newEmail = k.replaceAll(" " , "" ) + "@funplace.com";
            v.replaceEmailsIfExists("info@mohammadfaqusa.com", newEmail);
            return v;
        });


        printMap(contacts);

        printDashes();

        Contact mo = new Contact("mo", "mo@m.com");
        Contact replacedContact = contacts.replace("Mohammad Faqusa", mo);
        System.out.println("mo = " + mo);
        System.out.println("replacedContact = " + replacedContact);

        printDashes();

        Contact updatedMo = replacedContact.mergeContact(mo);
        System.out.println("The updated mo : " + updatedMo);

        boolean success = contacts.replace("mo", mo, replacedContact);

        if(success) {
            System.out.println("the contact : " + mo + " is replaced with : " + replacedContact);
        } else  {
            System.out.println("didin't match both key and value ");
        }

        printDashes();
        printMap(contacts);

        printDashes();

        success = contacts.remove("Mohammad Faqusa", mo);
        if(success ) {
            System.out.println("the contact mohammad faqusa is removed with value of " + replacedContact);
        }


    }

    private static void printMap(Map<String, Contact> contacts) {
        System.out.println("------------------------------------------");
        contacts.forEach((k, v) -> {
            System.out.println("key = " + k + " value : " + v);
        });
        System.out.println("------------------------------------------");

    }

    private static void printDashes() {
        System.out.println("------------------------------------------");

    }
}
