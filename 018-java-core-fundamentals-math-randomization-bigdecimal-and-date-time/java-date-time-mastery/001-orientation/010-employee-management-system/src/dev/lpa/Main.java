package dev.lpa;

import java.time.*;

public class Main {

    public static void main(String[] args) {

        EmployeeService service = new EmployeeService(Clock.fixed(Instant.parse("2027-01-10T09:15:00Z"), ZoneOffset.UTC));

        Employee employee = service.createEmployee("E001", "Alex", LocalDate.parse("2000-05-15"), LocalTime.of(8, 0), ZoneId.of("Europe/Berlin"), Duration.ofHours(8), LocalDate.parse("2027-01-01"),
                Period.ofMonths(6), LocalDateTime.parse("2027-01-11T10:00"));

        assert employee.getRegisteredAt()
                .equals(Instant.parse("2027-01-10T09:15:00Z"))
                : "Registration test failed";

        assert service.calculateContractEndDate(employee)
                .equals(LocalDate.of(2027, 7, 1))
                : "Contract end date test failed";

        assert service.calculateWorkEndTime(employee)
                .equals(LocalTime.of(16, 0))
                : "Work end time test failed";

        assert service.calculateInterviewInstant(employee)
                .equals(Instant.parse("2027-01-11T09:00:00Z"))
                : "Interview time test failed";

        assert service.formatRegistrationTime(employee)
                .equals("10/01/2027 10:15:00")
                : "Formatting test failed";

        System.out.println("All tests passed!");
    }
}
