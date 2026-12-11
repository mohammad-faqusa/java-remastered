import java.time.LocalDate;
import java.util.*;

public class Main {


    private static Map<String, Purchase> purchases = new LinkedHashMap<>();
    private static NavigableMap<String, Student> students = new TreeMap<>();

    public static void main(String[] args) {

        Course jmc = new Course("jmc101", "Java master class", "java");
        Course python = new Course("pyt101", "python master class", "python");


        addPurchase("Mohammad Faqusa", jmc, 123.213);
        addPurchase("Ehsan Faqusa", python, 123.213);
        addPurchase("Sami Drabea", jmc, 123.213);
        addPurchase("Ali Drabea", jmc, 333.333);
        addPurchase("Mohammad Drabea", python, 100.22);

        addPurchase("David Bombal", python, 100.22);
        addPurchase("Saul Waston", jmc, 110.22);


        System.out.println("------------------------------------------");
        students.forEach((k,v) -> System.out.println(k + ": " + v));

        NavigableMap<LocalDate, List<Purchase>> datedPurchases = new TreeMap<>();
        for (Purchase p : purchases.values()) {

            datedPurchases.compute(p.purchaseDate(),
                    (pdate, plist) -> {
                List<Purchase> list = (plist == null ) ? new ArrayList<>() : plist;
                list.add(p);
                return list;
                    });
        }

        datedPurchases.forEach((key, value) -> System.out.println(key + ": " + value));
    }

    private static void addPurchase(String name, Course course, double price) {

        Student existingStudent = students.get(name);
        if(existingStudent == null) {
            existingStudent = new Student(name, course);
            students.put(name, existingStudent);
        } else {
            existingStudent.addCourse(course);
        }

        int day = new Random().nextInt(1,15);
        String key  = course.courseId() + "_" + existingStudent.getId();

        int year = LocalDate.now().getYear();
        Purchase purchase = new Purchase(course.courseId(), existingStudent.getId(), price, year, day);
        purchases.put(key, purchase);
    }
}
