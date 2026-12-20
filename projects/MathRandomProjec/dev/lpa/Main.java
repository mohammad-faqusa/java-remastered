package dev.lpa;

import java.util.Random;

public class Main {

    public static void main(String[] args) {


//        int moreMax = Math.incrementExact(Integer.MAX_VALUE);

        // add exact, sub, ...

        System.out.println(Math.abs(-50));

        System.out.println(Math.max(-10, 10));

//        .min

        System.out.println("rounw down " + Math.round(10.2));
        System.out.println("rounw up " + Math.round(10.8));
        System.out.println("rounw ? =  " + Math.round(10.5));



        System.out.println("floor = " + Math.floor(10.8));
        System.out.println("ceil = " + Math.ceil(10.2));

        System.out.println("math sqrt " + Math.sqrt(100));
        System.out.println("math power  " + Math.pow(2,3));


        System.out.println("random : " + (int) (Math.random()*26 + 65));

        System.out.println("-".repeat(50));

        Random r = new Random();

        System.out.println(r.nextInt(25, 65));


        System.out.println("-".repeat(50));

        r.ints()
                .limit(10)
                .forEach(System.out::println);

        r.ints(0 , 10)
                .limit(10)
                .forEach(System.out::println);

        System.out.println("-".repeat(50));
        r.ints(10)
                .forEach(System.out::println);

        System.out.println("-".repeat(50));

        long nanoTime = System.nanoTime();
        Random pseudoRandom = new Random(nanoTime);
        pseudoRandom.ints(10, 0 , 10)
                .forEach(System.out::println);


    }
}
