package dev.lpa;

import java.util.Arrays;

public class LectureSolution {

    public static void main(String[] args) {

        Course pymc = new Course("PYMC", "Python master class");
        Course jmc = new Course("JMC", "Java Master Class");


        Student[] students = new Student[1000];

        Arrays.setAll(students, i-> Student.getRandomStudent());





    }
}
