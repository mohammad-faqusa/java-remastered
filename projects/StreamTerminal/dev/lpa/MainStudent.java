package dev.lpa;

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
    }
}
