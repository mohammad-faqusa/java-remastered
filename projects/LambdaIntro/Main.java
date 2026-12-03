import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Main {

    record Person(String firstName, String lastName) {

        @Override
        public String toString() {
            return "%s %s".formatted(firstName, lastName);
        }



    }

    @FunctionalInterface
    interface PrintInteger {

        void print(int x);
    }

    public static void printNumber(PrintInteger func) {

        func.print(55);

    }

    public static void sortingEmployees(Comparator<Person> comparator, List<Person> people) {

        people.sort(comparator);

    }

    public static void main(String[] args) {

        List<Person> people = new ArrayList<>(Arrays.asList(
                new Main.Person("Mohammad", "Faqosa"),
                new Main.Person("ali", "Drabea"),
                new Main.Person("sami", "Swetti"),
                new Main.Person("ahmad", "Drawish")
        ));

        // using anonymous class
        people.sort(new Comparator<Person>(){

            @Override
            public int compare(Person o1, Person o2) {
                return o1.lastName.compareTo(o2.lastName);
            }
        });

        System.out.println(people);

        sortingEmployees(new Comparator<Person>() {
            @Override
            public int compare(Person o1, Person o2) {
                return o1.firstName.compareTo(o2.firstName);
            }
        }, people);

        System.out.println(people);

        printNumber((x) -> {
            System.out.println("this is the number : " + x);
        });

        printNumber(new PrintInteger() {
            @Override
            public void print(int x) {
                System.out.println("here is another printing number " + x);
                System.out.println("from anonymous methdos");
            }
        });
    }
}
