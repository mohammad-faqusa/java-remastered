package dev.lpa;

import java.time.*;
import java.time.temporal.ChronoField;

public class Main {

    public static void main(String[] args) {

        testBerlinEmployee();
        testTokyoEmployee();
        System.out.println("All tests passed!");

        LocalDate date = LocalDate.now();

        for (ChronoField field : ChronoField.values()) {

            if (date.isSupported(field)) {

                System.out.printf("%-25s %d%n",
                        field,
                        date.getLong(field));
            }
        }

    }

    private static void testBerlinEmployee() {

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



    }

    private static void testTokyoEmployee() {

        EmployeeService service = new EmployeeService(Clock.fixed(Instant.parse("2027-01-10T16:00:00Z"), ZoneOffset.UTC));

        Employee employee = service.createEmployee("E002", "Sam", LocalDate.parse("1999-08-12"), LocalTime.of(23, 0), ZoneId.of("Asia/Tokyo"), Duration.ofHours(2), LocalDate.parse("2027-02-01"),
                Period.ofMonths(1), LocalDateTime.parse("2027-01-12T10:00"));

        assert employee.getRegisteredAt()
                .equals(Instant.parse("2027-01-10T16:00:00Z"))
                : "Registration test failed";

        assert service.calculateContractEndDate(employee)
                .equals(LocalDate.of(2027, 3, 1))
                : "Contract end date test failed";

        assert service.calculateWorkEndTime(employee)
                .equals(LocalTime.of(1, 0))
                : "Work end time test failed";

        assert service.calculateInterviewInstant(employee)
                .equals(Instant.parse("2027-01-12T01:00:00Z"))
                : "Interview time test failed";

        assert service.formatRegistrationTime(employee)
                .equals("11/01/2027 01:00:00")
                : "Formatting test failed";



    }
}
