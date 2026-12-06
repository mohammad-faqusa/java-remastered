import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {


    public record Person(String firstName, String lastName, int age) {

    }

    static void main(String[] args) {

        List<Person> people = new ArrayList<>(List.of(
                new Person("Mohammad", "Faqusa", 24),
                new Person("Saul", "Waston", 25),
                new Person("Husam" , "Nader", 20)
        ));

        people.sort(Comparator.comparing(Person::age));

        System.out.println(people);
    }

}
