import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        int currentYear = 2026;

        try {
//            System.out.println(getInputFromConsole(currentYear));
            System.out.println(getInputFromScanner(currentYear));
        } catch (NullPointerException e) {


        }


    }


    public static String getInputFromConsole(int currentYear) {

        String name = System.console().readLine("Hi, what is your name? ");
        System.out.println("Hi " + name + ", nice to meet you ");

        String userDateOfBirth = System.console().readLine("What is your date of birth? ");

        int age = currentYear - Integer.parseInt(userDateOfBirth);

        System.out.println("you are " + age + " old");
        return "";
    }

    public static String getInputFromScanner(int currentYear) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Hi, What is your name? ");
        String name = sc.nextLine();
        System.out.println("Hi " + name + ", nice to meet you ");


        boolean validDOB = false;

        int age = 0 ;

        do {
            System.out.println("what is your date of birth");
            age = checkData(currentYear, sc.nextLine());

            validDOB = age < 0 ? false : true;

        } while(!validDOB);


        return "you are " + age + " years old";
    }

    public static int checkData(int currentYear, String dataOfBirth) {
        int dob = Integer.parseInt(dataOfBirth);
        int minimumYear = currentYear - 125;

        if ((dob < minimumYear) || (dob > currentYear)) {
            return -1;
        }

        return (currentYear - dob);
    }
}