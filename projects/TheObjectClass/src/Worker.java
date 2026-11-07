import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Worker {

    private String name;
    private String birthDate;
    protected String endDate;

    public Worker(String name, String birthDate) {
        this.name = name;
        this.birthDate = birthDate;
    }

    public Worker() {

    }

    public int getAge() {
        int currentYear = 2026;
        int birthYear = dateToYear(birthDate);
        return currentYear - birthYear;
    }

    public double collectPay() {
        return 0;
    }

    public void terminate(String endDate) {
        this.endDate = endDate;
    }

    private int dateToYear(String date) {

        Pattern pattern = Pattern.compile("\\b(19\\d{2}|20\\d{2})\\b");
        Matcher matcher = pattern.matcher(date);

        if(matcher.find()) {

            String yearStr = matcher.group(1); // or matcher.group()
            int yearInt = Integer.parseInt(yearStr);
            return yearInt;
        }

        return -1;
    }

    @Override
    public String toString() {
        return "Worker{" +
                "name='" + name + '\'' +
                ", birthDate='" + birthDate + '\'' +
                ", endDate='" + endDate + '\'' +
                '}';
    }
}
