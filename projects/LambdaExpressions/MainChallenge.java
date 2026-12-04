import java.util.Arrays;
import java.util.Random;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

public class MainChallenge {


    public static void main(String[] args) {

        String intro = "Hello, I am mohammad faqusa and I am a computer engineer";

        Random random = new Random();

        Consumer<String> printWordsLambda = (s) -> {
            System.out.println(s + " word ");
        };

        Arrays.asList(intro.split(" ")).forEach(printWordsLambda);

        Consumer<String> printWords = s -> {
            System.out.println(s);
        };

        printWords.accept("hello world, this is mohammad");

        UnaryOperator<String> everySecondChar = s -> {
            StringBuilder returnVal = new StringBuilder();

            for(int i = 0; i < s.length() ; i++ ) {
                if(i % 2 == 1) {
                    returnVal.append(s.charAt(i));
                }
            }
            return returnVal.toString();
        };

        System.out.println(everySecondChar.apply("12345678"));

        everySecondCharacter(everySecondChar, "1234567890");

        Supplier<String> loveJava = () -> "I love java";

        String iLoveJava = loveJava.get();

        System.out.println(iLoveJava);
    }

    public static void everySecondCharacter(UnaryOperator<String> func, String str) {
        System.out.println(func.apply(str));
    }


}
