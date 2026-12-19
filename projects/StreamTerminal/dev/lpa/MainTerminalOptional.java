package dev.lpa;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class MainTerminalOptional {

    public static void main(String[] args) {


        Course pymc = new Course("PYMC", "Python master class");
        Course jmc = new Course("JMC", "Java Master Class");
//        Course jgc = new Course("JGC", "Building games with Java", 50);


        List<Student> students = Stream.generate(() -> Student.getRandomStudent(jmc, pymc))
                .limit(1000)
                .collect(Collectors.toList());

        int minage = 12;

        students.stream()
                .filter(s -> s.getAge() <= minage)
                .findAny()
                .ifPresentOrElse( s -> System.out.printf("Student %d from %s is %d%n", s.getStudentId(), s.getCountryCode(), s.getAge()),
                        () -> System.out.println("Didn't find any student under age  " + minage));

        students.stream()
                .filter(s -> s.getAge() <= minage)
                .min(Comparator.comparing(Student::getAge))
                .ifPresentOrElse( s -> System.out.printf("Student %d from %s is %d%n", s.getStudentId(), s.getCountryCode(), s.getAge()),
                        () -> System.out.println("Didn't find any student under age  " + minage));
        students.stream()
                .filter(s -> s.getAge() <= minage)
                .mapToInt(Student::getAge)
                .average()
                .ifPresentOrElse( d -> System.out.println(" the average is " + d), () -> System.out.println("could not find any student"));



    }
}
