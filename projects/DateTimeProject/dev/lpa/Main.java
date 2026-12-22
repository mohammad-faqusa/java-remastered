package dev.lpa;

import java.time.LocalDate;
import java.time.Month;
import java.time.temporal.ChronoField;

public class Main {

    public static void main(String[] args) {

        LocalDate today = LocalDate.now();
        System.out.println(today);

        LocalDate five5 = LocalDate.of(2002,5,5);

        LocalDate may5th = LocalDate.of(2002, Month.MAY, 5);

        LocalDate day125 = LocalDate.ofYearDay(2022, 125);

        LocalDate may5 = LocalDate.parse("2002-05-05");
        System.out.println(may5);


        System.out.println(may5.getYear());
        System.out.println(may5.getMonth());
        System.out.println(may5.getMonthValue());
        System.out.println(may5.getDayOfMonth());
        System.out.println(may5.getDayOfWeek());
        System.out.println(may5.getDayOfYear());



        System.out.println(may5.get(ChronoField.YEAR));
        System.out.println(may5.get(ChronoField.MONTH_OF_YEAR));
        System.out.println(may5.get(ChronoField.DAY_OF_MONTH));
        System.out.println(may5.get(ChronoField.DAY_OF_YEAR));

        System.out.println(may5.withYear(2000));
        System.out.println(may5.withMonth(6));
        System.out.println(may5.withDayOfMonth(4));
        System.out.println(may5.withDayOfYear(126));
        System.out.println(may5);
        System.out.println(may5.with(ChronoField.DAY_OF_YEAR, 126 ));

        System.out.println(may5.plusYears(12));
        System.out.println(may5.plusWeeks(52));



        System.out.println("may5 > today? " + may5.isAfter(today));
        System.out.println("may5 < today? " + may5.isBefore(today));
        System.out.println("may5 compare to today " + may5.compareTo(today));

        System.out.println("is leap ? " + today.isLeapYear());

    }
}
