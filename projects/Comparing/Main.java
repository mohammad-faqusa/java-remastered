import java.util.Arrays;
import java.util.Comparator;
import java.util.Random;

public class Main  {

    public static void main(String[] args) {

        Integer five = 5;

        Integer[] others = {5,123,32,-5,1,4,2};

        for (Integer i : others) {
            int val = five.compareTo(i);
            System.out.printf("%d %s %d : compareTo=%d%n", five, (val == 0 ? "=" : (val < 0 ? "<" : ">")), i , val);
        }

        String banana = "banana";
        String[] fruit = {"apple", "banana", "pear", "BANANA"};
        for (String s : fruit) {
            int val = banana.compareTo(s);
            System.out.printf("%s %s %s : compareTo=%d%n", banana, (val == 0 ? "=" : (val < 0 ? "<" : ">")), s , val);

        }

        Arrays.sort(fruit);
        System.out.println(Arrays.toString(fruit));



        Student mohamamd = new Student("mohammad");
        Student[] students = new Student[]{mohamamd, new Student("ahmad")};
        System.out.println(Arrays.toString(students));

        Comparator<Student> gpaSroter = new StudentGPAComparator();

        Arrays.sort(students , gpaSroter);
        System.out.println(Arrays.toString(students));
    }


}

class StudentGPAComparator implements Comparator<Student> {

    @Override
    public int compare(Student o1, Student o2) {
        return (o1.gpa + o1.name).compareTo(o2.gpa + o2.name);
    }
}

class Student implements Comparable<Student>{

    private static int LAST_ID = 1000;
    private static Random random = new Random();

    private int id;
    protected double gpa;


    String name;
    public Student(String name) {
        this.name = name;
        this.id = LAST_ID++;
        gpa = random.nextDouble(100);

    }


    @Override
    public String toString() {
        return "%d - %s (%.2f)".formatted(id, name, gpa);
    }

    @Override
    public int compareTo(Student o) {
        return Integer.valueOf(id).compareTo(Integer.valueOf(o.id));
    }
}