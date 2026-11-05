public class Main {

    public static void main(String[] args) {

        for (int counter = 0; counter < 6; counter++) {
            System.out.println(counter);
        }

        System.out.println("10,000 at 2% interest = " + calculateInterest(10000, 2));
        System.out.println("10,000 at 3% interest = " + calculateInterest(10000, 3));
        System.out.println("10,000 at 4% interest = " + calculateInterest(10000, 4));
        System.out.println("10,000 at 5% interest = " + calculateInterest(10000, 5));

        // we use loop instead


        for (double rate = 2.0 ; rate  <= 5.0  ; rate++) {
            System.out.println("10000 at " + rate + " interest = " + calculateInterest(10000, rate));

        }

        for (double rate = 7.5 ; rate <= 10; rate+=0.25) {
            System.out.println("100 at " + rate + " interest = " + calculateInterest(100, rate));

        }
    }

    public static double calculateInterest(double amount , double interestRate) {
        return (amount * (interestRate / 100));
    }
}
