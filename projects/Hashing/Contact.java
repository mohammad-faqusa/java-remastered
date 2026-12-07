import java.util.HashSet;
import java.util.Set;

public class Contact {

    String name;
    Set<String> emails = new HashSet<>();
    Set<String> phones = new HashSet<>();

    public Contact(String name) {
        this.name = name;
    }

    public Contact(String name, String email) {
        this.name = name;
        emails.add(email);
    }

    public Contact(String name, long phone) {
        this.name = name;
        phones.add(convertPhoneFormat(phone));
    }

    public Contact(String name,String email,  long phone) {
        this.name = name;
        phones.add(convertPhoneFormat(phone));
        emails.add(email);

    }

    public Contact mergeContact(Contact other) {
        Set<String> newPhones = new HashSet<>(phones);
        newPhones.addAll(other.phones);
        Set<String> newEmails = new HashSet<>(emails);
        newEmails.addAll(other.emails);

        Contact contact = new Contact(name);
        contact.emails = newEmails;
        contact.phones = newPhones;
        return contact;
    }


    private static String convertPhoneFormat(long phone) {
        String phoneStr = String.valueOf(phone);
        return "(%s) %s-%s".formatted(phoneStr.substring(0,3), phoneStr.substring(3, 6), phoneStr.substring(6));
    }

    @Override
    public String toString() {
        return "%-15s %-15s %-15s".formatted(name, phones, emails);
    }

    // constructors
    //name
    // name , email 
    // name , long phone 
    // name , email, long phone 

    // methods 
    //getName()
    //toString
    //Contact mergeontactData(Contact contact) 

}