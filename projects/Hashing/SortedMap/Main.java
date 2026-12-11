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

        int currentYear = LocalDate.now().getYear();

        LocalDate firstDate = LocalDate.ofYearDay(currentYear, 1);
        LocalDate week1 = firstDate.plusDays(7);
        Map<LocalDate, List<Purchase>> week1Purchases = datedPurchases.headMap(week1);
        Map<LocalDate, List<Purchase>> week2Purchases = datedPurchases.tailMap(week1);

        System.out.println("------------------------------------------------");
        week1Purchases.forEach((key, value) -> System.out.println(key + ": "+ value));


        System.out.println("------------------------------------------------");
        week2Purchases.forEach((key, value) -> System.out.println(key + ": "+ value));


        displayStatus(1, week1Purchases);
        displayStatus(2, week2Purchases);

        System.out.println("--------------------------------------------");
        LocalDate lastDate = datedPurchases.lastKey();
        var previousEntry = datedPurchases.lastEntry();



        while(previousEntry != null ) {
            List<Purchase> lastDaysData = previousEntry.getValue();
            System.out.println(lastDate + " purchases : " + lastDaysData.size());

            LocalDate prevDate = datedPurchases.lowerKey(lastDate);
            previousEntry = datedPurchases.lowerEntry(lastDate);
            lastDate = prevDate;

        }

        System.out.println("----------------------------------------");

        var reversed = datedPurchases.descendingMap();
        LocalDate firstSmallestDate = reversed.firstKey();
        var nextEntry = reversed.pollFirstEntry();

        while(nextEntry != null ) {
            List<Purchase> lastDaysPurchases = nextEntry.getValue();
            System.out.println(firstSmallestDate + " purchases : " + lastDaysPurchases.size());

            LocalDate nextDate = reversed.higherKey(firstSmallestDate);
//            nextEntry = reversed.higherEntry(firstDate);
            nextEntry = reversed.pollFirstEntry();
            firstDate = nextDate;
        }

        System.out.println("------------------------------------------------");
        datedPurchases.forEach((k,v) -> );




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


    private static void displayStatus(int period, Map<LocalDate, List<Purchase>> periodDate) {

        System.out.println("--------------------------------------------------------");
        Map<String, Integer> weeklyCounts = new TreeMap<>();
        periodDate.forEach((key, value) -> {
            System.out.println(key + ": " + value);
            for (Purchase p : value) {
                weeklyCounts.merge(p.courseId(), 1, (prev, current) -> {
                    return prev + current;
                });
            }
        });
        System.out.printf("Week %d Purchases = %s%n", period, weeklyCounts);
    }
}
