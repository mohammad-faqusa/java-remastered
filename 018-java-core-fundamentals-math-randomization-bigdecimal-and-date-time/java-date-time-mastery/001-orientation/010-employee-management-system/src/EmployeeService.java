import java.time.*;

public class EmployeeService {

    private Clock clock;

    public EmployeeService(Clock clock) {
        this.clock = clock;
    }

    public Employee createEmployee(String id, String name, LocalDate birthDate , LocalTime dailyStartTime, ZoneId officeZone, Duration dailyWorkingLength, LocalDate contractStartDate, Period contractLength, LocalDateTime localInterviewDateTime) {

        Employee employee = new Employee(id, name, birthDate, dailyStartTime, officeZone, Instant.now(clock), dailyWorkingLength, contractStartDate, contractLength, localInterviewDateTime);

        return employee;
    }
}
