import java.util.Random;

public class Main {

    public static void main(String[] args) {

        DayOfTheWeek weekDay = DayOfTheWeek.TUES;
        System.out.println(weekDay);
//        weekDay = DayOfTheWeek.SUN;

        for (int i = 0; i < 10; i++) {
            weekDay = getRandomDay();
            System.out.printf("Name is %s, Ordinal Value = %d%n", weekDay.name(), weekDay.ordinal());
            if(weekDay == DayOfTheWeek.FRI) {
                System.out.println("found friday !!");
            }
        }

        System.out.printf("the name is %s, ordinal value = %d%n", weekDay.name(), weekDay.ordinal());



    }

    public static DayOfTheWeek getRandomDay() {
        int randomInteger = new Random().nextInt(7);
        var allDays = DayOfTheWeek.values();
        return allDays[randomInteger];
    }
}
