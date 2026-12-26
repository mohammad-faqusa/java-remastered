package dev.lpa;

import java.time.*;
import java.time.format.DateTimeFormatter;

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

//        ZonedDateTime zonedDateTime = ZonedDateTime.of(employee.getLocalInterviewDateTime(),employee.getOfficeZone());
        ZonedDateTime zonedDateTime = employee.getLocalInterviewDateTime().atZone(employee.getOfficeZone());

//        Instant exactInterviewTime = Instant.from(zonedDateTime);
        Instant exactInterviewTime = zonedDateTime.toInstant();

        return exactInterviewTime;
    }

    public String formatRegistrationTime(Employee employee) {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/uuuu HH:mm:ss");
        ZonedDateTime zonedDateTimeRegistration = employee.getRegisteredAt().atZone(employee.getOfficeZone());
        String formatted = zonedDateTimeRegistration.format(formatter);

        return formatted;
    }
}
