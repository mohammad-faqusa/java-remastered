import java.time.*;
import java.time.temporal.ChronoField;
import java.time.temporal.TemporalAccessor;
import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) {

        TemporalInspector inspector = new TemporalInspector();

        TemporalAccessor localDate = Instant.ofEpochSecond(0).atZone(ZoneOffset.UTC).toLocalDate();
        TemporalAccessor localTime = LocalTime.of(15, 30, 45);
        TemporalAccessor instant = Instant.ofEpochSecond(50);
        LocalDateTime localDateTime = LocalDateTime.parse("2027-01-10T23:30");
        TemporalAccessor zonedDateTime = localDateTime.toInstant(ZoneOffset.UTC).atZone(ZoneId.of("Europe/Berlin"));



        for (TemporalAccessor temporalAccessor : List.of(localDate, localTime, instant, localDateTime, zonedDateTime)) {

            Map<ChronoField, Long> supportedFields = inspector.inspect(temporalAccessor);

            System.out.println(supportedFields);

            for (ChronoField chronoField : supportedFields.keySet()) {
                System.out.println(chronoField + " supported to convert to int ? : " + inspector.canReadAsInt(temporalAccessor, chronoField));
            }

        }


    }
}
