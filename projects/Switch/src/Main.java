public class Main {

    public static void main(String[] args) {

        System.out.println(printDayOfWeek(0));
        System.out.println(printDayOfWeek(1));
        System.out.println(printDayOfWeek(2));
        System.out.println(printDayOfWeek(3));
        System.out.println(printDayOfWeek(4));
        System.out.println(printDayOfWeek(5));
        System.out.println(printDayOfWeek(6));


        System.out.println(printWeekDay(0));
        System.out.println(printWeekDay(1));
        System.out.println(printWeekDay(2));
        System.out.println(printWeekDay(3));
        System.out.println(printWeekDay(4));
        System.out.println(printWeekDay(5));
        System.out.println(printWeekDay(6));

        int id = 1;

        switch (id) {
            case 1:
                String type= "temp";
            break;
            case 2:
                type = "humidity";
                break;
            default:

        }
    }


    public static String printDayOfWeek(int day) {

        return switch (day) {
            case 0 -> "sunday";
            case 1 -> "mondey";
            case 2 -> "tusday";
            case 3 -> "wednesday";
            case 4 -> "thursday";
            case 5 -> "friday";
            case 6 -> "sat";
            default -> {
                System.out.println("not expected value in switch");
                yield "invalid day";
            }
        };
    }

    public static String printWeekDay(int day) {
        if (day == 0) {
            return "sunday";
        }
        if (day == 1)
            return "mondey";
        if (day == 2)
            return "tusday";
        if (day == 3)
            return "wednesday";
        if (day == 4)
            return "thursday";
        if (day == 5)
            return "friday";
        if (day == 6)
            return "sat";

        System.out.println("unexpected value");
        return "none of weekdays ";
    }
}
