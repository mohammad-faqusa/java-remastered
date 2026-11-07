public class StringMethods {

    public static void notmain(String[] args) {
        String birthDate = "30/05/2002";
        int startingIndex = birthDate.indexOf("2002");
        System.out.println("starting index = " + startingIndex);
        System.out.println("birth year " + birthDate.substring(startingIndex));


        String newDate = String.join("/", "30", "5", "2002");
        System.out.println(newDate);

        newDate = "25";
        newDate = newDate.concat("/");
        newDate = newDate.concat("5");
        newDate = newDate.concat("/");
        newDate = newDate.concat("2002");

        System.out.println(newDate);

        System.out.println(newDate.replace('/', '-'));
        System.out.println(newDate);

        System.out.println("abc\n".repeat(3).indent(3));


        

    }
}
