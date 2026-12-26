package dev.lpa;

import java.time.*;

public class Employee {


    final String id;
    final String name;
    final LocalDate birthDate;
    LocalTime dailyStartTime;
    ZoneId officeZone;
    final Instant registeredAt;
    Duration dailyWorkingLength;
    final LocalDate contractStartDate;
    final Period contractLength;
    LocalDateTime localInterviewDateTime;

    public Employee(String id, String name, LocalDate birthDate, LocalTime dailyStartTime, ZoneId officeZone, Instant registeredAt, Duration dailyWorkingLength, LocalDate contractStartDate, Period contractLength, LocalDateTime localInterviewDateTime) {
        this.id = id;
        this.name = name;
        this.birthDate = birthDate;
        this.dailyStartTime = dailyStartTime;
        this.officeZone = officeZone;
        this.registeredAt = registeredAt;
        this.dailyWorkingLength = dailyWorkingLength;
        this.contractStartDate = contractStartDate;
        this.contractLength = contractLength;
        this.localInterviewDateTime = localInterviewDateTime;
    }
}
