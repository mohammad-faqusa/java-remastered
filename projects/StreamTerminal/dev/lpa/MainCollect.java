package dev.lpa;

import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class MainCollect {

    public static void main(String[] args) {

        Course pymc = new Course("PYMC", "Python master class");
        Course jmc = new Course("JMC", "Java Master Class");
        Course jgc = new Course("JGC", "Building games with Java", 50);


        List<Student> students = Stream.generate(() -> Student.getRandomStudent(jmc, pymc, jgc))
                .limit(5000)
                .toList();

        Set<Student> australianStudents = students.stream()
                .filter((s) -> s.getCountryCode().equalsIgnoreCase("au"))
                .collect(Collectors.toSet());

        System.out.println("# of Australian students = " + australianStudents.size());


        Set<Student> underthirtyStudents = students.stream()
                .filter((s) -> s.getAge() < 30)
                .collect(Collectors.toSet());

        System.out.println("# of  students under thirty = " + underthirtyStudents.size());


        Set<Student> youngAussies1 = new TreeSet<>(Comparator.comparing(
                Student::getStudentId
        ));

        youngAussies1.addAll(australianStudents);
        youngAussies1.retainAll(underthirtyStudents);
        System.out.println("the students id : ");
        youngAussies1.forEach(s -> System.out.print(s.getStudentId() + " "));

        System.out.println();

        Set<Student> youngaus2 = students.stream()
                .filter((s) -> s.getCountryCode().equalsIgnoreCase("au"))
                .filter((s) -> s.getAge() < 30)
//                .sorted()
                .collect(() -> new TreeSet<>(Comparator.comparing(Student::getStudentId)), TreeSet::add, TreeSet::addAll);


        String countryList = students.stream()
                .map(Student::getCountryCode)
                .distinct()
                .sorted()
                .reduce("", (r, v) -> r + " " + v);

        System.out.println(countryList);

//        ### steps
//- copy the two courses
//- add third course , titles (Creaeting games in java)
//- generate 5000 students
//- ger percent completed for all students just the java masterclass , using reduce


        double sum = students.stream()
                .mapToDouble(s -> s.getPercentComplete("JGC"))
                .reduce(0, Double::sum);
//                .sum();

        double averagePercent = sum * 1d / students.size();

        int  edgeScore = (int) (1.25 * averagePercent);

        var topStudents = students.stream()
                .filter(s -> s.getMonthsSinceActive() == 0)
                .filter(s -> s.getPercentComplete("JGC") >= edgeScore)
                .limit(10)
                .collect(() -> new TreeSet<>(Comparator.comparing(Student::getYearsSinceEnrolled)), TreeSet::add, TreeSet::addAll);

        topStudents.forEach(System.out::println);




    }
}
