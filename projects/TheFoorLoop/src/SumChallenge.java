public class SumChallenge {

    public static void main(String[] args) {
        int sum = 0;

        for (int i = 1, count = 0; i <= 1000; i++) {
            if (count == 5)
                break;
            if (i % 3 == 0 && i % 5 == 0) {
                sum += i;
                count++;
                System.out.println(i);
            }
        }

        System.out.println("the sum is " + sum);
    }
}
