package dev.lpa;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static java.util.stream.Collectors.*;

public class MainMapping {


    public static void main(String[] args) {


        Course pymc = new Course("PYMC", "Python master class");
        Course jmc = new Course("JMC", "Java Master Class");
        Course jgc = new Course("JGC", "Building games with Java", 50);


        List<Student> students = Stream.generate(() -> Student.getRandomStudent(jmc, pymc, jgc))
                .limit(5000)
                .toList();


        var mappedStudents = students.stream()
                .collect(Collectors.groupingBy(Student::getCountryCode));

        mappedStudents.forEach((k, v) -> System.out.println(k + " " + v.size()));

        System.out.println("-".repeat(50));

        int minAge = 25;

        var youngSet = students.stream()
                .collect(Collectors.groupingBy(Student::getCountryCode, filtering(s -> s.getAge() <= minAge, toList())));


        var experianced = students.stream()
                .collect(partitioningBy(Student::hasProgrammingExperience));

        System.out.println("the experienced students : " + experianced.get(true).size());

        var expCount = students.stream()
                .collect(partitioningBy(Student::hasProgrammingExperience, counting() ));

        System.out.println(expCount);

        var experiancedAndActive = students.stream()
                .collect(partitioningBy( s -> s.hasProgrammingExperience() && s.getMonthsSinceActive() == 0 , counting()));

        System.out.println(expCount);

        var multilevel = students.stream()
                .collect(groupingBy(Student::getCountryCode, groupingBy(Student::getGender)));

        multilevel.forEach((k , v) -> {
            System.out.println(k);
            v.forEach((k1, v1) -> {
                System.out.println("\t " + k1 + " " + v1.size());
            });
        });



    }
}
