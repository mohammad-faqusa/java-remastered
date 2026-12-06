import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {


    public record Person(String firstName, String lastName, int age) {

    }

    public static void main(String[] args) {

        List<Person> people = new ArrayList<>(List.of(
                new Person("Mohammad", "Faqusa", 24),
                new Person("Saul", "Waston", 25),
                new Person("Husam" , "Nader", 20)
        ));

        people.sort(Comparator.comparing(Person::age));

        System.out.println(people);

        people.sort((s1, s2) -> s1.firstName().compareTo(s2.firstName()));
        System.out.println(people);

        people.sort((s1, s2) -> s1.lastName().compareTo(s2.lastName()));
        System.out.println(people);



    }

}
