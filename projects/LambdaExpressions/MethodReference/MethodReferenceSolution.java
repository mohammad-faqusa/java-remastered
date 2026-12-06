import java.util.List;
import java.util.Random;
import java.util.function.Function;



public class MethodReferenceSolution {

    record Person(String name) {
        private String addLast() {
            name
        }
    }



    private static Random random = new Random();

    public static void main(String[] args) {

        String[] names = {"Mohammad", "Ahmad", "Saul", "Ali", "Sami", "Husam", "Zed"};

        List<Function<String, String>> functions = List.of(
                String::toLowerCase,
                MethodReferenceSolution::addMiddleName,
                Person()

        )

    }

    private static String addMiddleName(String name) {

        return name + " " + (char) random.nextInt((int) 'a', (int) 'z' + 1);
    }
}
