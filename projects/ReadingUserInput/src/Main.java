import java.util.Scanner;

public class Main {

    public static void main(String[] args) {


        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        int counter = 1;
        Scanner sc = new Scanner(System.in);

        System.out.println("Min Max tracker , you can press q to quit ");

        while (true) {

            System.out.println("Enter a number here : ");
            String number = sc.nextLine();

            if (number.charAt(0) == 'q') {
                System.out.println("quitting from the min max tracker ");
                break;
            }

            try {
                int intNumber = Integer.parseInt(number);

                if (min > intNumber) min = intNumber;
                if (max < intNumber) max = intNumber;


            } catch (NumberFormatException e) {
                System.out.println("Invalid Input... quitting from the application");
                break;
            }

        }

        System.out.println("max " + max);
        System.out.println("min " + min);

    }
}