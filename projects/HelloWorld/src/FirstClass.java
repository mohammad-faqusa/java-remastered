public class FirstClass {
    public static void main(String[] args) {

        double first = 20 , second = 80;

        boolean isComplete = (first + second) * 100 % 40 == 0;

        System.out.println(isComplete);

        if(!isComplete) {
            System.out.println("I got some remainder");
        }
    }
}