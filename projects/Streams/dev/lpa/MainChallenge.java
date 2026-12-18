package dev.lpa;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class MainChallenge {



    public static void main(String[] args) {
        Map<Character, Stream> mapStreams = new LinkedHashMap<>();

        int startIndex = 1;

        for (char c : "BINGO".toCharArray()) {
            mapStreams.put(c,
                    Stream.iterate(startIndex, n -> n + 1)
                            .limit(startIndex + 14)
                            .map(s -> "" + c + s)
            );
            startIndex += 15;
        }

        mapStreams.values().forEach(s -> s.forEach(System.out::println));

        System.out.println("-".repeat(50));



        Random random = new Random();

        Stream.generate(() -> random.nextInt(1, 16))
                .distinct()
                .limit(15)
                .map(i -> "O" + i)
                .sorted()
                .forEach(System.out::println);



        System.out.println("-".repeat(50));

        IntStream.iterate((int) 'A' , i -> i <= (int) 'z' , i -> i + 1)
//                .skip(5)
                .filter(i -> String.valueOf((char) i).toUpperCase().compareTo("F") <= 0)
                .forEach(s -> System.out.print((char) s + " "));


        System.out.println();
        Stream.generate(() -> random.nextInt((int)'A', (int)'Z' + 1))
                .distinct()
                .limit(26)
                .sorted()
                .forEach(d -> System.out.printf("%c ", d));
    }
}
