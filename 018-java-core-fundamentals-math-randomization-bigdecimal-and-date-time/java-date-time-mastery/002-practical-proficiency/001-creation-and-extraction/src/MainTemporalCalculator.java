import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class MainTemporalCalculator {


    public static void main(String[] args) {

        TemporalCalculator calculator = new TemporalCalculator();

        LocalDate localDate = LocalDate.now();
        LocalTime localTime = LocalTime.now();
        Instant instant = Instant.now();

        List<ChronoUnit> supportedLocalDates = calculator.supportedUnits(localDate);
        List<ChronoUnit> supportedLocalTime = calculator.supportedUnits(localTime);
        List<ChronoUnit> supportedInstant = calculator.supportedUnits(instant);

        assert supportedLocalDates.contains(ChronoUnit.DAYS);
        assert supportedLocalDates.contains(ChronoUnit.MONTHS);
        assert !supportedLocalDates.contains(ChronoUnit.HOURS);

        assert supportedLocalTime.contains(ChronoUnit.HOURS);
        assert !supportedLocalTime.contains(ChronoUnit.DAYS);

        assert supportedInstant.contains(ChronoUnit.DAYS);
        assert !supportedInstant.contains(ChronoUnit.MONTHS);

        System.out.println("succeed");


    }
}
