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
    private Duration  dailyWorkingLength;
    private ZonedDateTime contractStartDate;
    private Month contractLength;
    private LocalDateTime localInterviewDateTime;


    public Employee(int id, String name, LocalDate birthDate, LocalTime dailyStartTime, ZoneId officeZone, ZonedDateTime registeredAt, int dailyWorkingLength, ZonedDateTime contractStartDate, Month contractLength, LocalDateTime localInterviewDateTime) {
        this.id = id;
        this.name = name;
        this.birthDate = birthDate;
        this.dailyStartTime = dailyStartTime;
        this.officeZone = officeZone;
        this.registeredAt = registeredAt;
        this.dailyWorkingLength = Duration.ofHours(dailyWorkingLength);
        this.contractStartDate = contractStartDate;
        this.contractLength = contractLength;
        this.localInterviewDateTime = localInterviewDateTime;
    }


}
