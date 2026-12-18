package dev.lpa;

import java.util.*;

public class Main {


    public static void main(String[] args) {


        List<String> bingPool = new ArrayList<>(75);

        int start = 1;

        for (char c : "BINGO".toCharArray()) {
            for (int i = start; i < (start + 15); i++) {
                bingPool.add("" + c + i);
//                System.out.println("" + c + i);

            }
            start +=15;
        }

        Collections.shuffle(bingPool);

        for (int i = 0; i < 15; i++) {
            System.out.println(bingPool.get(i));
        }

        System.out.println("-".repeat(50));

//        List<String> firstOnes = bingPool.subList(0, 15);
        List<String> firstOnes = new ArrayList<>(bingPool.subList(0, 15));


        firstOnes.sort(Comparator.naturalOrder());
        firstOnes.replaceAll(s -> {
            if(s.indexOf('G') == 0 || s.indexOf('O') == 0) {
                String updated = s.charAt(0) + "-" + s.substring(1);
                System.out.print(updated + " ");
                return updated;
            }
            return s;
        });

        System.out.println();

        System.out.println("-".repeat(50));


        var tempStream = bingPool.stream()
                .limit(15)
                .filter(s -> s.indexOf('G') == 0 || s.indexOf('O') == 0)
                .map(s -> s.charAt(0) + "-" + s.substring(1))
                .sorted();
//                .forEach(s -> System.out.print(s + " "));

        tempStream.forEach(s -> System.out.print(s + " "));

        System.out.println("-".repeat(50));

        tempStream.forEach(s -> System.out.print(s + " "));



        System.out.println();

        System.out.println("-".repeat(50));
        for (int i = 0; i < 15; i++) {
            System.out.print(bingPool.get(i));
        }
        System.out.println();


        System.out.println("-".repeat(50));


    }
}
