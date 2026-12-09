import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {

    public static void main(String[] args) {

        List<Contact> emails = ContactData.getData("email");
        List<Contact> phones = ContactData.getData("phone");

        Set<Contact> emailContacts = new HashSet<>(emails);
        Set<Contact> phonesContacts = new HashSet<>(phones);

        printData("Phone List" , phonesContacts);
        printData("email List" , emailContacts);

        int index = emails.indexOf(new Contact("Mohammad Faqusa"));
        System.out.println(index);
        Contact mohammad = emails.get(index);
        mohammad.addEmail("cotede");
        System.out.println(mohammad);

        Set<Contact> unionAB = new HashSet<>();
        unionAB.addAll(emailContacts);
        unionAB.addAll(phonesContacts);
        printData("a union of emails and phones ", unionAB);

        Set<Contact> intersectAB = new HashSet<>(emailContacts);
        intersectAB.retainAll(phonesContacts);
        printData("intersect " , intersectAB);

        Set<Contact> intersectBA = new HashSet<>(phonesContacts);
        intersectAB.retainAll(emailContacts);
        printData("intersect " , intersectBA);

        Set<Contact> AminusB = new HashSet<>(phonesContacts);
        AminusB.removeAll(emailContacts);
        printData("minus " , AminusB);



    }

    public static void printData(String header, Collection<Contact> contacts) {
        System.out.println("----------------------------------------------------------");
        System.out.println(header);
        System.out.println("----------------------------------------------------------");

        contacts.forEach(System.out::println);

    }
}
