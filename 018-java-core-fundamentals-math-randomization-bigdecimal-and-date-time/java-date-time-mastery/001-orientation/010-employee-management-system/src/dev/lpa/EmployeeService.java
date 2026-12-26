package dev.lpa;

import java.time.*;

public class EmployeeService {

    private final Clock clock;

    public EmployeeService(Clock clock) {
        this.clock = clock;
    }

    public Employee createEmployee(String id, String name, LocalDate birthDate, LocalTime dailyStartTime, ZoneId officeZone, Duration dailyWorkingLength, LocalDate contractStartDate, Period contractLength, LocalDateTime localInterviewDateTime) {

        Employee employee = new Employee(id, name, birthDate, dailyStartTime, officeZone, Instant.now(clock), dailyWorkingLength, contractStartDate, contractLength, localInterviewDateTime);

        return employee;
    }

    public LocalDate calculateContractEndDate(Employee employee) {

        LocalDate endDate = employee.getContractStartDate().plus(employee.getContractLength());
        return endDate;
    }

    public LocalTime calculateWorkEndTime(Employee employee) {

        LocalTime endTime = employee.getDailyStartTime().plus(employee.getDailyWorkingLength());
        return endTime;
    }

    public Instant calculateInterviewInstant(Employee employee) {

        ZonedDateTime zonedDateTime = ZonedDateTime.of(employee.getLocalInterviewDateTime(),employee.getOfficeZone());

        Instant exactInterviewTime = Instant.from(zonedDateTime);

        return exactInterviewTime;
    }
}
