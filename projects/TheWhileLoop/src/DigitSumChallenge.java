public class DigitSumChallenge {

    public static void main(String[] args) {

        System.out.println(sumDigits(123));

        System.out.println(isPerfectNumber(6));
    }

    public static int sumDigits(int number) {
        if(number < 0) return -1;
        int sum = 0;

        while(number > 0) {
            sum += number % 10;
            number /= 10;
        }

        return sum;
    }

    public static boolean isPerfectNumber(int number) {

        if(number < 1) return false;

        int sumOfFactors = 0;

        int factor = 0;

        while(factor < number) {
            factor++;

            if(factor == number)
                break;
            if(number % factor != 0) continue;

            sumOfFactors+= factor;


        }

        if (number == sumOfFactors) return true;

        return false;
    }

    
}
