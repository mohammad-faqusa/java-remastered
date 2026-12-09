import java.util.*;

public class TreeSetMain {

    public static void main(String[] args) {

        List<Contact> phones = ContactData.getData("phone");
        List<Contact> emails = ContactData.getData("email");

//        NavigableSet<Contact> sorted = new TreeSet<>(phones);
        Comparator<Contact> mySort = Comparator.comparing(Contact::getName);
        NavigableSet<Contact> sorted = new TreeSet<>(mySort);
        sorted.addAll(phones);
        sorted.forEach(System.out::println);

        NavigableSet<String> justNames = new TreeSet<>();
        phones.forEach(c -> justNames.add(c.getName()));

        justNames.forEach(System.out::println);

        Contact min = Collections.min(sorted, sorted.comparator());
        Contact max = Collections.max(sorted, sorted.comparator());

        System.out.println(min);
        System.out.println(max);

        Contact daffy = new Contact("Mohammad Faqusa");
        Contact daisy = new Contact("Ali Drabea");
        Contact snoppy = new Contact("Musa Ali");
        Contact archie = new Contact("archie ");

        for (Contact contact : List.of(daffy, daisy, snoppy, archie)) {
            System.out.printf("ceiling (%s) = %s%n" , contact.getName(), sorted.ceiling(contact));
            System.out.printf("higher %s = %s%n ", contact.getName(), sorted.higher(contact));
        }

        System.out.println(sorted.headSet(daffy));
        System.out.println(sorted.tailSet(daffy));
        System.out.println(sorted.subSet(daisy, true, snoppy, true));


        // headset method
        // tailset method
    }
}
