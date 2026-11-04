public class Main {

    public static void main(String[] args) {

        System.out.println(getQuarterEnhanced("wednesday"));

    }


    static String getQuarterEnhanced(String month) {
        return switch (month) {
            case "JANUARY", "FEBRUARY", "MARCH" -> "1st";
            case "APRIL", "MAY", "JUNE" -> "2nd";
            case "JULY", "AUGUST", "SEPTEMPER" -> "3rd";
            case "OCTOBER", "NOVEMBER", "DECEMBER" -> "4th";
            default -> {
                String badResponse = month + "is bad";
//                return badResponse; wrong
                yield badResponse;
            }
        };

    }
}
