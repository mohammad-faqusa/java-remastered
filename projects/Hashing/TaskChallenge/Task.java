import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public record Task(String assigne, String projectName, String taskDescription, Status status,
                   Priority priority) implements Comparable<Task> {

    private static Set<Task> allTasks = new HashSet<>();
    private static Scanner sc;

    static {
        try {
            String str = "";
            sc = new Scanner(new File("/home/acer/java-remastered/projects/Hashing/TaskChallenge/data.csv"));
            String assigne = "";
            while(sc.hasNext()) {
                String[] strArr = sc.nextLine().split(",");
                Arrays.asList(strArr).replaceAll(String::trim);
                if(strArr.length == 1) {
                    assigne = strArr[0].split(" ")[0].split("'s")[0];
                } else {
                    allTasks.add(new Task(assigne, strArr[0], strArr[1], strArr.length == 4 ? Status.PROGRESS : Status.ASSIGNED , Priority.valueOf(strArr[2].toUpperCase())));
                }


            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public static void printTasks(String assigne, Set<Task> tasks) {
        System.out.println("the tasks of " + assigne);
        tasks.forEach(System.out::println);
    }


    @Override
    public int compareTo(Task o) {
        return Comparator.comparing(Task::projectName).thenComparing(Task::taskDescription).compare(this, o);

    }

    enum Status {
        ASSIGNED, PROGRESS, NOT_ASSIGNED;
    }

    enum Priority {
        HIGH, LOW, MEDIUM;
    }

    public static Set<Task> getTasks(String assigne) {

        Set<Task> specialTasks = new HashSet<>();

        allTasks.forEach(s ->{
            if (s.assigne.equalsIgnoreCase(assigne))
                specialTasks.add(s);
        });

        return specialTasks;
    }

}
