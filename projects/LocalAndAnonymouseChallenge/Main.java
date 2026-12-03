import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {


    public static void main(String[] args) {

        List<Employee> employees = new ArrayList<>(List.of(
                new Employee("mohammad", "faqosa", "30/10/2012"),
                new Employee("ahmad", "faqosa", "30/5/2017"),
                new Employee("ahmad", "faqosa", "30/5/2015"),
                new Employee("ali", "faqosa", "30/6/2015"),
                new Employee("sami", "faqosa", "30/2/2012")
        ));


        setupEmployees(employees);

    }

    private static <T extends Employee> void setupEmployees(List<T> list ) {

        class DecoratedEmployee  {

            private String fullName;
            private int numberOfYears;
            private Employee employee;



            public DecoratedEmployee(T employee) {
                this.employee = employee;
                this.fullName = employee.firstName() + " " + employee.lastName();
                numberOfYears = 2026 - Integer.valueOf(employee.dateStarted().split("/")[2]);
            }

            @Override
            public String toString() {
                return "%-15s %8d".formatted(fullName, numberOfYears);
            }

        }



        List<DecoratedEmployee> newList = new ArrayList<>();

        for (T t : list) {
            newList.add(new DecoratedEmployee(t));
        }

        newList.sort(new Comparator<DecoratedEmployee>() {

            @Override
            public int compare(DecoratedEmployee o1, DecoratedEmployee o2) {
                if(o1.fullName.compareTo(o2.fullName) == 0 ) {
                    return o1.numberOfYears - o2.numberOfYears;
                }
                return o1.fullName.compareTo(o2.fullName) ;
            }
        });

        for (DecoratedEmployee decoratedEmployee : newList) {
            System.out.println(decoratedEmployee);
        }
    }
}
