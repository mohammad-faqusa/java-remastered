package dev.lpa;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;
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

    }
}
