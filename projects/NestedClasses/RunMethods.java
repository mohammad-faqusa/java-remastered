import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class RunMethods {

    public static void main(String[] args) {
        List<StoreEmployee> employees = new ArrayList<>(List.of(
                new StoreEmployee(1001, "mohammad", 2002,"sdf"),
                new StoreEmployee(1011, "ahmad", 2003, "sdfsdf"),
                new StoreEmployee(1023, "osama", 2004, "apple phone"),
                new StoreEmployee(1201, "ali", 2001, "car"),
                new StoreEmployee(1051, "sami", 2019, "vegtables")
        ));


        var c0 = new Employee.EmployeeComparator<StoreEmployee>();
        var c1 = new StoreEmployee().new StoreComparator<StoreEmployee>();

        class NameSort implements Comparator<StoreEmployee> {

            @Override
            public int compare(StoreEmployee o1, StoreEmployee o2) {
                return o1.getName().compareTo(o2.getName());
            }
        }

        var c2 = new NameSort();

        var c4 = new Comparator<StoreEmployee>() {

            @Override
            public int compare(StoreEmployee o1, StoreEmployee o2) {
                return o1.getName().compareTo(o2.getName());
            }
        };


        sortIt(employees, c0);

        sortIt(employees, c1);
        sortIt(employees, c2);
        sortIt(employees, c4);
        sortIt(employees, (o1, o2) -> o1.getName().compareTo(o2.getName()));
    }

    public static <T> void sortIt(List<T> list, Comparator<? super T> comparator) {

        System.out.println("sorting with comparator : " + comparator.toString());

        list.sort(comparator);
        for (T employee : list) {
            System.out.println(employee);
        }
    }
}
