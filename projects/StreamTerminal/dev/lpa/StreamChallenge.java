package dev.lpa;

import java.util.*;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamChallenge {

    public static void main(String[] args) {


        Course pymc = new Course("PYMC", "Python master class", 40);
        Course jmc = new Course("JMC", "Java Master Class", 45);
        Course jgc = new Course("JGC", "Building games with Java", 50);
        Course cpp = new Course("CPP", "C++ class mastery", 50);

        Course[] courses = new Course[]{pymc, jmc, jgc, cpp};

        Random random = new Random();
        Consumer<Student> addRandomCourses = (s) -> {
            int numberofCourses = random.nextInt(0, 5);
            Collections.shuffle(Arrays.asList(courses));
            for (int i = 0; i < numberofCourses; i++) {
                s.addCourse(courses[i]);
            }
        };


        List<Student> students = Stream.generate(Student::getRandomStudent)
                .limit(10000)
                .toList();

        students.forEach(addRandomCourses);

        // how many students are enrolled in each course ?

        Map<String, List<CourseEngagement>> studentsEnrolledInEachClass  = students.stream()
                .map(s -> s.getEngagementMap())
                .flatMap(map -> map.values().stream())
                .collect(Collectors.groupingBy(CourseEngagement::getCourseCode));

        Map<String, Integer> numberOfStudentsEnrolledInEachClass = new HashMap<>();

        studentsEnrolledInEachClass.forEach((k,v) -> numberOfStudentsEnrolledInEachClass.put(k, v.size()));



        System.out.println("students enrolled in each class : " + numberOfStudentsEnrolledInEachClass);

        // how many studetns are taking 1 , 2 , or 3 courses

        Map<Integer, Integer> studentsForNumberofCourses = students.stream()
                .collect(Collectors.groupingBy(s -> s.getEngagementMap().values().size()))
                .entrySet()
                .stream()
                .collect(Collectors.toMap(Map.Entry::getKey, en -> en.getValue().size()));

        System.out.println(studentsForNumberofCourses);

        // the average percentage complete for all courses


        var mapAveragePercentage = studentsEnrolledInEachClass.entrySet()
                .stream()
//                .peek(System.out::println)
                .map(entry -> Map.entry(entry.getKey(), entry.getValue()
                        .stream()
                        .mapToDouble(CourseEngagement::getPercentComplete)
                                        .peek(System.out::println)
                        .average()
                        ))
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

        System.out.println(mapAveragePercentage);



    }
}
