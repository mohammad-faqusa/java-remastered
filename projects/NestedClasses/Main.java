import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<StoreEmployee> employees = new ArrayList<>(List.of(
                new StoreEmployee(1001, "mohammad", 2002,"sdf"),
                new StoreEmployee(1011, "ahmad", 2003, "sdfsdf"),
                new StoreEmployee(1023, "osama", 2004, "apple phone"),
                new StoreEmployee(1201, "ali", 2001, "car"),
                new StoreEmployee(1051, "sami", 2019, "vegtables")
        ));

        var comparator = new StoreEmployee().new StoreComparator<>();


        employees.sort(comparator);

        System.out.println(employees);

        addPigLatinName(employees);


    }


    private static void addPigLatinName(List<? extends StoreEmployee> list) {

        String lastName = "Faqosa";

        class DecoratedEmployee extends StoreEmployee implements Comparable<DecoratedEmployee> {

            private String pigLatinName;
            private Employee originalInstance;

            public DecoratedEmployee(String pigLatinName, Employee originalInstance) {
                this.pigLatinName = pigLatinName;
                this.originalInstance = originalInstance;
            }

            @Override
            public String toString() {
                return originalInstance.toString() + " " + pigLatinName;
            }

            @Override
            public int compareTo(DecoratedEmployee o) {
                return pigLatinName.compareTo(o.pigLatinName);
            }
        }

        List<DecoratedEmployee> newList = new ArrayList<>(list.size());

        for (StoreEmployee storeEmployee : list) {
            String name = storeEmployee.getName();
            String pigLatin = name.substring(1) + name.charAt(0) + "ay";
            newList.add(new DecoratedEmployee(pigLatin, storeEmployee));
        }


        newList.sort(null);

        for (DecoratedEmployee decoratedEmployee : newList) {
            System.out.println(decoratedEmployee);
        }

    }
}
