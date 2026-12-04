import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Supplier;

public class Main {

    public static void main(String[] args) {

        List<String> list = new ArrayList<>(List.of(
                "mohammad", "ahmad", "khaled", "husam", "ali", "sami", "mamdoh"
        ));

        list.replaceAll(s -> (s.toUpperCase().charAt(0) + s.substring(1)));
        System.out.println(list);

        list.forEach(s -> System.out.println(s));

        String[] emtpyString = new String[10];
        System.out.println(Arrays.toString(emtpyString));

        Arrays.fill(emtpyString, ",");

        System.out.println(Arrays.toString(emtpyString));

        Arrays.setAll(emtpyString, i -> "" + i);

        System.out.println(Arrays.toString(emtpyString));

        Random random = new Random();

        String[] randomNumberes = randomelySelectedValues(new String[]{"mohammad", "ehsan", "ali", "husam", "samir" , "suhaib", "flan"}, () -> random.nextInt(0,100));

        System.out.println(Arrays.toString(randomNumberes));



    }

    public static <T> T calculator(BinaryOperator<T> function, T value1, T value2) {

        T result = function.apply(value1,value2);
        System.out.println("Result of operation : " + result);
        return result;
    }

    public static <T> void processPoint(T t1, T t2, BiConsumer<T, T> consumer) {
        consumer.accept(t1, t2);
    }

    public static String[] randomelySelectedValues(String[] values, Supplier<Integer> s) {

        String[] selectedValues = new String[values.length];
        for (int i = 0; i < values.length; i++) {
            selectedValues[i] = values[s.get()%values.length] + "";
        }
        return selectedValues;
    }
}
