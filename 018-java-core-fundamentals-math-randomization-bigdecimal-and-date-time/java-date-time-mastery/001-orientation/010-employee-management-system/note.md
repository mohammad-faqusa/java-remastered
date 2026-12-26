# 010 — Employee Management System

## Purpose

Apply the orientation concepts together in one small, plain Java project. The emphasis is domain modeling: local calendar data, global timeline, zone information, elapsed versus calendar amounts, formatting and deterministic current time.

Read [exercises.md](exercises.md) before coding. No implementation or answer key is provided. Record your design decisions in this file as you work.

## Design notes

- Why did you choose each temporal type?
- Which values identify a global instant, and which need more context?
- Why should the clock be injectable?


```java

import java.time.*;

public class Employee {

    private static int LAST_ID;

    private int id;
    private String name;
    private LocalDate birthDate;
    private LocalTime dailyStartTime;
    private ZoneId officeZone;
    private static final Instant fixedInstant = Instant.parse("2027-01-10T09:15:00Z");
    private static final Clock fixedClock = Clock.fixed(fixedInstant, ZoneOffset.UTC);
    private ZonedDateTime registeredAt;
    private Duration dailyWorkingLength;
    private ZonedDateTime contractStartDate;
    private Month contractLength;
    private LocalDateTime localInterviewDateTime;


}


```
- the id can be long or int or string, 
- the name type is string 
- the birthdate is localDAte, it does not matter zonedbased, just date 
- daily start time takes localTime. no need for zoned based, it is just a routine for the same area 
- officeZone is type of ZoneId to store the zone rules 
- fixedClock is a type of clock using instant that we test according to 
- dailyWorkingLength
- 

[Back to curriculum](../../README.md)
