package dev.lpa;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.time.temporal.ChronoField;
import java.time.temporal.ChronoUnit;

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

        System.out.println("-".repeat(50));
        may5.datesUntil(may5.plusDays(7)).forEach(System.out::println);

        System.out.println("-".repeat(50));
        may5.datesUntil(may5.plusYears(1), Period.ofDays(7)).forEach(System.out::println);


        LocalTime time = LocalTime.now();
        System.out.println(time);

        LocalTime sevenAM = LocalTime.of(7,0);
        System.out.println(sevenAM);

        LocalTime seventThirty = LocalTime.of(7,30, 15);
        System.out.println(seventThirty);

        LocalTime sevenPM = LocalTime.parse("19:00");
        LocalTime seventhirtypm = LocalTime.parse("19:30:15.1000");

        System.out.println(sevenPM.get(ChronoField.AMPM_OF_DAY));
        System.out.println(sevenAM.get(ChronoField.AMPM_OF_DAY));

        System.out.println(seventhirtypm.getHour());
        System.out.println(sevenPM.get(ChronoField.HOUR_OF_AMPM));

        sevenAM.plus(24, ChronoUnit.HOURS);

        LocalDateTime todayAndNow = LocalDateTime.now();
        System.out.println(todayAndNow);

        LocalDateTime may5Noon = LocalDateTime.of(2022, 5, 5, 12, 0);
        System.out.printf("%tD %tr %n", may5Noon, may5Noon);

        System.out.printf("%1$tF %1$tT %n", may5Noon);

        System.out.println(todayAndNow.format(DateTimeFormatter.ISO_WEEK_DATE));

        DateTimeFormatter dft = DateTimeFormatter.ofLocalizedDate(FormatStyle.FULL);
        System.out.println(todayAndNow.format(dft));

        dft = DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM);
        System.out.println(todayAndNow.format(dft));

        LocalDateTime may6Noon = may5Noon.plusHours(24);
        System.out.println(may6Noon.format(dft));





    }
}
