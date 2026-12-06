import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.function.Function;

public class MethodReferenceChallenge {

    public static void main(String[] args) {




        String[] names = {"Mohammad", "Ahmad", "Saul", "Ali", "Sami", "Husam", "Zed"};

        List<Function<String, String>> functions = List.of(
                String::toLowerCase,
                MethodReferenceChallenge::addMiddleName,
                MethodReferenceChallenge::getFirstName,
                MethodReferenceChallenge::reverse,
                String::toUpperCase
        );

        List<String> newNames = Arrays.asList(names).stream()
                .map(s -> functions.get(0).apply(s))
                .map(s -> functions.get(1).apply(s))
                .map(s -> {
                    String firstName = functions.get(2).apply(s);
                    String lastName = functions.get(3).apply(firstName);
                    return s + " " + lastName;
                })
                .map(s -> functions.get(4).apply(s))
                .toList();

        for (String name : names) {
            System.out.println(name);
        }

        System.out.println();
        System.out.println();

        for (String newName : newNames) {
            System.out.println(newName);
        }
    }

    private static String addMiddleName(String name) {

        Random random = new Random();

        return name + " " + switch(random.nextInt(1,4)) {
            case 1 -> "A";
            case 2 -> "B";
            case 3 -> "C";
            default -> "D";
        };
    }

    private static String reverse(String name) {

        String newName = "";

        for (String c : name.split("")) {
            newName = c + newName;
        }

        return newName;
    }

    private static String addLast(String name) {

        return name + " " + name.split(" ")[0];
    }

    private static String getFirstName(String name) {
        return name.split(" ")[0];
    }

}
