import java.time.*;

public class Employee {


    private String id;
    private String name;
    private LocalDate birthDate;
    private LocalTime dailyStartTime;
    private ZoneId officeZone;
    private Clock fixedClock;
    private Instant registeredAt;
    private Duration  dailyWorkingLength;
    private LocalDate contractStartDate;
    private Month contractLength;
    private LocalDateTime localInterviewDateTime;


    public Employee(String id, String name, LocalDate birthDate, LocalTime dailyStartTime, ZoneId officeZone, Clock fixedClock, Instant registeredAt, Duration dailyWorkingLength, LocalDate contractStartDate, Month contractLength, LocalDateTime localInterviewDateTime) {
        this.id = id;
        this.name = name;
        this.birthDate = birthDate;
        this.dailyStartTime = dailyStartTime;
        this.officeZone = officeZone;
        this.fixedClock = fixedClock;
        this.registeredAt = registeredAt;
        this.dailyWorkingLength = dailyWorkingLength;
        this.contractStartDate = contractStartDate;
        this.contractLength = contractLength;
        this.localInterviewDateTime = localInterviewDateTime;
    }
}
