## Coding Exercise 044: Mobile Phone Contacts: Managing a List of Names & Calls

```java

import java.util.ArrayList;

public class MobilePhone {
    // write code here
    private String myNumber;
    private ArrayList<Contact> myContacts;

    public MobilePhone(String phoneNumber) {
        myNumber = phoneNumber;
        myContacts = new ArrayList<>(); 
    }
    
    public boolean addNewContact(Contact contact) {
        for(Contact c : myContacts) {
            if(c.getName().equals(contact.getName())) return false; 
        }
        myContacts.add(contact);
        return true; 
    }
    
    public boolean updateContact(Contact oldContact , Contact newContact) {
        if(!myContacts.contains(oldContact)) {
            return false; 
        }
        int contactIndex = myContacts.indexOf(oldContact); 
        myContacts.set(contactIndex, newContact);
        return true; 
    }
    
    public boolean removeContact(Contact contact) {
        
        if(!myContacts.contains(contact)) {
            return false; 
        }
        
        myContacts.remove(contact); 
        return true; 
    }
    
    public int findContact(Contact contact) {
        return myContacts.indexOf(contact); 
    }
    
    public int findContact(String contactStr) {
        for(Contact contact : myContacts) {
            if(contact.getName().equals(contactStr)) {
                return myContacts.indexOf(contact); 
            }
        }
        return -1; 
    } 
    
    public Contact queryContact(String name) {
        
        int index = findContact(name); 
        if(index == -1 ) return null; 
        
        return myContacts.get(index); 
    }
    
    public void printContacts() {
        System.out.println("Contact List:");
        int count = 1; 
        for(Contact c : myContacts) {
            System.out.printf("%d. %s -> %s%n",count++, c.getName(), c.getPhoneNumber());
        }
    }
}


public class Contact {
    
    private String name; 
    private String phoneNumber; 
    
    public Contact(String name, String phoneNumber) {
        this.name = name; 
        this.phoneNumber = phoneNumber;
    }
    
    public String getName() {
        return name; 
    }
    
    public String getPhoneNumber() {
        return phoneNumber; 
    }
    
    public static Contact createContact(String name, String phoneNumber) {
        return new Contact(name, phoneNumber); 
    }

}
```