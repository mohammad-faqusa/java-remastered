import java.time.DateTimeException;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.temporal.ChronoField;
import java.time.temporal.ChronoUnit;
import java.time.temporal.UnsupportedTemporalTypeException;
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

        System.out.println("succeed supported units");

        assert calculator.add(LocalDate.of(2027, 1, 31), 1, ChronoUnit.MONTHS).equals(LocalDate.of(2027,2,28));
        assert calculator.subtract(LocalDate.of(2027, 1, 10), 5, ChronoUnit.DAYS).equals(LocalDate.of(2027,1,5));
        assert calculator.add(LocalTime.of(23, 30), 2, ChronoUnit.HOURS).equals(LocalTime.of(1,30));


        try {
            calculator.add(LocalDate.now(), 5, ChronoUnit.HOURS);
            throw new RuntimeException("could not throw the assertion exception ");
        } catch (UnsupportedTemporalTypeException e) {
            System.out.println("successfolly catched the assertion exception");
        }

        try {
            calculator.add(Instant.now(), 5, ChronoUnit.MONTHS);
            throw new RuntimeException("could not throw the assertion exception ");
        } catch (UnsupportedTemporalTypeException e) {
            System.out.println("successfolly catched the assertion exception");
        }

        System.out.println("testing add and subtract untis succesd");



        assert calculator.distance(LocalDate.of(2027, 1, 10), LocalDate.of(2027, 1, 25), ChronoUnit.DAYS) == 15;
        assert calculator.distance(LocalDate.of(2027, 1, 10), LocalDate.of(2027, 1, 25), ChronoUnit.WEEKS) == 2;
        assert calculator.distance(LocalDate.of(2027, 1, 25), LocalDate.of(2027, 1, 10), ChronoUnit.WEEKS) == -2;
        assert calculator.distance(LocalDate.of(2027, 1, 31), LocalDate.of(2027, 2, 28), ChronoUnit.MONTHS) == 0;
        assert calculator.distance(LocalTime.of(23, 30), LocalTime.of(1, 30), ChronoUnit.HOURS) == -22;


        System.out.println("testing distance is succeed");

        assert calculator.replaceField(LocalDate.of(2027, 1, 31), ChronoField.MONTH_OF_YEAR, 2).equals(LocalDate.of(2027, 2, 28));
        assert calculator.replaceField(LocalDate.of(2028, 2, 29), ChronoField.YEAR, 2027).equals(LocalDate.of(2027, 2, 28));
        assert calculator.replaceField(LocalTime.of(15, 30), ChronoField.HOUR_OF_DAY, 8).equals(LocalTime.of(8, 30));

        try {

            calculator.replaceField(LocalDate.of(2027, 2, 10), ChronoField.DAY_OF_MONTH, 29);

            throw new RuntimeException("failed to get temporal exception");
        } catch (DateTimeException e) {
            System.out.println("succeed to get date time exception ");
        }
    }
}
