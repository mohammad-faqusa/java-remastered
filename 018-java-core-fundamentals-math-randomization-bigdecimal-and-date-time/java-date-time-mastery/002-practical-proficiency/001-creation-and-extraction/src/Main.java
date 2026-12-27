import java.time.*;
import java.time.temporal.ChronoField;
import java.time.temporal.TemporalAccessor;
import java.util.Map;

public class Main {

    public static void main(String[] args) {

        TemporalInspector inspector = new TemporalInspector();

        TemporalAccessor localDate = Instant.ofEpochSecond(0).atZone(ZoneOffset.UTC).toLocalDate();
        TemporalAccessor localTime = LocalTime.of(15, 30, 45);
        TemporalAccessor instant = Instant.ofEpochSecond(50);
        LocalDateTime localDateTime = LocalDateTime.parse("2027-01-10T23:30");
        ZonedDateTime zonedDateTime = localDateTime.toInstant(ZoneOffset.UTC).atZone(ZoneId.of("Europe/Berlin"));


        
//        for (TemporalAccessor temporalAccessor : List.of(localDate, localTime, instant, localDateTime, zonedDateTime)) {
//
//            Map<ChronoField, Long> supportedFields = inspector.inspect(temporalAccessor);
//
//            System.out.println(supportedFields);
//
//            for (ChronoField chronoField : supportedFields.keySet()) {
//                System.out.println(chronoField + " supported to convert to int ? : " + inspector.canReadAsInt(temporalAccessor, chronoField));
//            }
//
//        }

        Map<ChronoField, Long> fields =
                inspector.inspect(LocalDate.of(1970, 1, 1));

        assert fields.get(ChronoField.EPOCH_DAY) == 0L;

        assert !fields.containsKey(ChronoField.HOUR_OF_DAY);

        assert !inspector.canReadAsInt(
                LocalDate.of(1970, 1, 1),
                ChronoField.EPOCH_DAY
        );


        Clock clock = Clock.fixed(Instant.parse("2027-01-10T23:30:00Z"), ZoneOffset.UTC);

        Instant instant1 = Instant.now(clock);

        ZonedDateTime berlinZoneDateTime = instant1.atZone(ZoneId.of("Europe/Berlin"));

        LocalDate berlinDate = LocalDate.from(berlinZoneDateTime);

        assert berlinDate.equals(LocalDate.of(2027, 1, 11));

        assert berlinZoneDateTime.toLocalTime().equals(LocalTime.of(0,30)) : "not equal to 00:30 in berlin ";

        assert berlinZoneDateTime.toInstant().equals(instant1);


        try {
            LocalDate.from(instant1);

            throw new AssertionError("Expected DateTimeException");

        } catch (DateTimeException e) {
            System.out.println("Test passed");
        }
    }
}
