import java.util.Comparator;
import java.util.Random;

public class Student implements QueryItem, Comparable<Student>{

    private static int ID_INDEX = 1000;

    private int id;
    private String name;
    private String course;
    private int yearStarted;

    private static String[] namesArr = {"John", "Mohammad", "Ahamd" , "Ali", "Husam" , "Essa", "Khaled"};
    private static String[] coursesArr = {"Python", "Java", "Arabic", "English", "History", "Math"};

    protected static Random random = new Random();

    public Student() {
        id = ID_INDEX++;
        name = namesArr[random.nextInt(namesArr.length)];
        course = coursesArr[random.nextInt(coursesArr.length)];
        yearStarted = random.nextInt(2018,2026);
    }


    @Override
    public boolean findMatches(String fName, String value) {
        return switch(fName.toUpperCase()) {
            case "NAME" -> value.equalsIgnoreCase(name);
            case "COURSE" -> value.equalsIgnoreCase(course);
            case "YEARSTARTED" -> yearStarted == Integer.valueOf(value);
            default -> false;
        };
    }

    @Override
    public int compareTo(Student o) {
        return Integer.valueOf(id).compareTo(o.id);
    }

    @Override
    public String toString() {
        return "%-8d %-15s %-15s %8d".formatted(id, name, course, yearStarted);
    }

    public static class CompareStudentsByName implements Comparator<Student> {

        @Override
        public int compare(Student o1, Student o2) {
            return o1.name.toLowerCase().compareTo(o2.name.toLowerCase());
        }
    }
}


