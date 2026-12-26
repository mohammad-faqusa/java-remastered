import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Month;

public class Main {

    public static void main(String[] args) {


        long timeStamp = System.currentTimeMillis();
        LocalDateTime dateTime = LocalDateTime.now();

        System.out.println("this is time stamp " + timeStamp);
        System.out.println("this is local date time currently : " + dateTime);

        long timestampinseconds = timeStamp/1000;
        System.out.println("tiem stamp in seconds = " + timestampinseconds);


        // instant
        System.out.println("-".repeat(50));
        System.out.println("instants");
        System.out.println("-".repeat(50));

        Instant instant = Instant.parse("1970-01-01T00:00:05.123456789Z");

        System.out.println(instant.getEpochSecond());
        System.out.println(instant.toEpochMilli());
        System.out.println(instant.getNano());


//        System.out.println(LocalDate.parse("30/05/2002"));
        System.out.println(LocalDateTime.parse("2026-12-25T14:30:00"));


        LocalDate date = LocalDate.now();
        Month month = date.getMonth();

        int monthNumber = date.getMonthValue();

        System.out.println(month);
        System.out.println(monthNumber);

    }
}
