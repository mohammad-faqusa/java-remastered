import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Employee> employees = new ArrayList<>(List.of(
                new Employee(1001, "mohammad", 2002),
                new Employee(1011, "ahmad", 2003),
                new Employee(1023, "osama", 2004),
                new Employee(1201, "ali", 2001),
                new Employee(1051, "sami", 2019)
        ));

        employees.sort(new Employee.EmployeeComparator<Employee>("yearStarted").reversed());

        System.out.println(employees);
    }
}
