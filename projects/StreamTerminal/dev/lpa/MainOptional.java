package dev.lpa;

import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class MainOptional {

    public static void main(String[] args) {


        Course pymc = new Course("PYMC", "Python master class");
        Course jmc = new Course("JMC", "Java Master Class");
        Course jgc = new Course("JGC", "Building games with Java", 50);


        List<Student> students = Stream.generate(() -> Student.getRandomStudent(jmc, pymc, jgc))
                .limit(1000)
                .collect(Collectors.toList());


        Optional<Student> o1 = getStudent(null, "first");
        System.out.println("Empty = " + o1.isEmpty() + " , present = " + o1.isPresent());
        System.out.println(o1);



    }

    private static Optional<Student> getStudent(List<Student> list, String type) {

        if(list == null || list.size() == 0) {
            return Optional.empty();
        } else if (type.equalsIgnoreCase("first")) {
            return Optional.of(list.get(0));
        } else if (type.equalsIgnoreCase("last")) {
            return Optional.of(list.get(list.size() - 1));
        }
        return Optional.of(list.get(new Random().nextInt(0, list.size())));
    }
}
