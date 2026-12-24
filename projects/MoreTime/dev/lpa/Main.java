package dev.lpa;

import java.time.Instant;
import java.time.ZoneId;
import java.util.HashSet;
import java.util.Set;
import java.util.TimeZone;

public class Main {

    public static void main(String[] args) {

        System.setProperty("user.timezone", "UTC");

        System.out.println(ZoneId.systemDefault());

        System.out.println("Number of zone IDs = " + ZoneId.getAvailableZoneIds().size());

//        ZoneId.getAvailableZoneIds().stream()
////                .filter(s -> s.contains("Australia"))
//                .map(ZoneId::of)
//                .sorted(Comparator.comparing(s -> s.getRules().toString().substring(s.getRules().toString().length() - 7)))
//
//                .forEach(s -> System.out.println(s.getId() + ": " + s.getRules()));

        Set<String> jdk8Zones = ZoneId.getAvailableZoneIds();
        String[] alternate = TimeZone.getAvailableIDs();
        Set<String> oldWay = new HashSet<>(Set.of(alternate));

        jdk8Zones.removeAll(oldWay);
        System.out.println(jdk8Zones);
        System.out.println(oldWay);

        ZoneId bet = ZoneId.of("BET", ZoneId.SHORT_IDS);
        System.out.println(bet);


        Instant instantNow = Instant.now();
        System.out.println(instantNow);



    }
}
