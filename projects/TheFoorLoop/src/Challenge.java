public class Challenge {

    public static void main(String[] args) {
        System.out.println("0 is " + (isPrime(0) ? "not a prime " : " a prime "));
        System.out.println("3 is " + (isPrime(3) ? "not a prime " : " a prime "));
        System.out.println("5 is " + (isPrime(5) ? "not a prime " : " a prime "));
        System.out.println("6 is " + (isPrime(6) ? "not a prime " : " a prime "));
        System.out.println("7 is " + (isPrime(7) ? "not a prime " : " a prime "));


        System.out.println(listPrimeNumbers(1, 1000));
    }

    public static int listPrimeNumbers(int min, int max) {
        int count = 0;
        for (int i = min; i <= max; i++) {
            if (isPrime(i)) {
                System.out.print(i + " ");
                count++;
            }
        }
        System.out.println("");

        return count;
    }

    public static boolean isPrime(int wholeNumber) {

        for (int i = 2; i < wholeNumber / 2; i++) {
            if (wholeNumber % i == 0)
                return false;
        }
        return true;


    }
}
