package dev.lpa;

import java.time.*;

public class Employee {


    private final String id;
    private final String name;
    private final LocalDate birthDate;
    private LocalTime dailyStartTime;
    private ZoneId officeZone;
    private final Instant registeredAt;
    private Duration dailyWorkingLength;
    private final LocalDate contractStartDate;
    private final Period contractLength;
    private LocalDateTime localInterviewDateTime;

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

    LocalDate getContractStartDate() {
        return contractStartDate;
    }

    Period getContractLength() {
        return contractLength;
    }

    LocalTime getDailyStartTime() {
        return dailyStartTime;
    }

    Duration getDailyWorkingLength() {
        return dailyWorkingLength;
    }

    LocalDateTime getLocalInterviewDateTime() {
        return localInterviewDateTime;
    }

    ZoneId getOfficeZone() {
        return officeZone;
    }

    Instant getRegisteredAt() {
        return registeredAt;
    }
}
