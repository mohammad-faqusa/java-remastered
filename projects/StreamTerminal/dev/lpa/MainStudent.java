package dev.lpa;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class MainStudent {

    public static void main(String[] args) {


        Course pymc = new Course("PYMC", "Python master class");
        Course jmc = new Course("JMC", "Java Master Class");
        Student tim = new Student("AU", 2019, 30, "M",
                true, jmc, pymc);

        tim.watchLecture("JMC", 10, 5, 2019);
        tim.watchLecture("PYMC", 11, 4, 2019);

        System.out.println(tim);

        Stream.generate(() -> Student.getRandomStudent(jmc, pymc))
                .limit(10)
                .forEach(System.out::println);

        System.out.println("-".repeat(50));

        // how many femal and male students are in the group ?

        ArrayList<Student> studentGroup = new ArrayList<>(
                Stream.generate(() -> Student.getRandomStudent())
                        .limit(100)
                        .toList()
        );


        // how many males and females
        var maleCount = studentGroup.stream().filter(s -> s.getGender().equalsIgnoreCase("m")).count();
        var femaleCount = studentGroup.stream().filter(s -> s.getGender().equalsIgnoreCase("f")).count();

        System.out.println("male = " + maleCount + " female = " + femaleCount);

        // 3 age reanges : less than 30, between 30 and 60 , 60

        var lessThan30 = studentGroup.stream().sorted(Comparator.comparing(Student::getAge)).takeWhile(s -> s.getAge() < 30).count();
        var between30and60 = studentGroup.stream().sorted(Comparator.comparing(Student::getAge)).filter(s -> s.getAge() >= 30 && s.getAge() <= 60).count();
        var moreThan60 = studentGroup.stream().sorted(Comparator.comparing(Student::getAge)).dropWhile(s -> s.getAge() <= 60).count();

        System.out.println("less than 30 = " + lessThan30 + " between = " + between30and60 + ", more than 60 = " + moreThan60);

        // usmmary statistics on the students age

        var ageStatistics = studentGroup.stream().mapToInt(Student::getAge).summaryStatistics();
        System.out.println(ageStatistics);

        // what countries are students from

        var countries = studentGroup.stream().map(Student::getCountryCode).distinct().toList();
        System.out.print("The countries : ");

        countries.forEach(s -> System.out.print(s + " "));


        // are theere students still active and have been enrolled for more than 7 years ?
        System.out.println();
        var more7andActive = studentGroup.stream().anyMatch(s -> s.getYearEnrolled() > 7);
        System.out.println("are there students enrolled more than 7 years and active ? " + more7andActive);

        // select 5 of the students above and print their information out
        var the5Students = studentGroup.stream().sorted(Comparator.comparing(Student::getYearsSinceEnrolled).reversed()).takeWhile(s -> s.getYearsSinceEnrolled() > 7).limit(5).toArray(Student[]::new);
        System.out.println();
        System.out.println("-".repeat(50));
        System.out.println("the five students : ");
        for (Student student : the5Students) {
            System.out.println(student);
        }

        var the5Students2 = studentGroup.stream()
                .sorted(Comparator.comparing(Student::getYearsSinceEnrolled)
                        .reversed())
                .takeWhile(s -> s.getYearsSinceEnrolled() > 7)
                .collect(Collectors.toList()); // mutalbe reduction

        Collections.shuffle(the5Students2);

        System.out.println("-".repeat(50));
        the5Students2.forEach(System.out::println);





    }
}
