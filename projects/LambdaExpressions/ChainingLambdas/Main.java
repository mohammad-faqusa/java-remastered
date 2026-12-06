import java.util.Arrays;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class Main {

    public static void main(String[] args) {

        String name = "Mohammad";
        Function<String, String> uCase = String::toUpperCase;
        Function<String, String> toLower = String::toLowerCase;
        System.out.println(uCase.apply(name));

        Function<String, String> lastName = s -> s.concat(" Faqosa");
        Function<String, String> uCaseLatName = uCase.andThen(lastName);

        System.out.println(uCaseLatName.apply(name));

        uCaseLatName = uCaseLatName.compose(lastName);

        System.out.println(uCaseLatName.apply(name));

        System.out.println(((Function<String, String>) String::toLowerCase).compose(uCase).compose(lastName).apply(name));
        System.out.println(uCase.compose(lastName).apply(name));


        String[] names = {"Mohammad", "Ahmad", "Husam"};

        Consumer<String> s0 = s -> System.out.print(s.charAt(0) + " ");
        Consumer<String> s1 = s -> System.out.print("- ");
        Consumer<String> s2 = System.out::print;
        Consumer<String> s3 = s -> System.out.println();
        Predicate<String> s4 = s -> s.equals("mohammad");
        Consumer<Boolean> s5 = s -> {
            if(s) System.out.print(" Hello mohammad ");
        };


        Arrays.asList(names).forEach(s0
                .andThen(s1)
                .andThen(s2)
                .andThen(s3)
//                .andThen(s4)
//                .andThen(s5)
        );

        Predicate<String> p1 = s -> s.equalsIgnoreCase("mohammad");
        Predicate<String> p2 = s -> s.equalsIgnoreCase("ahmad");
        Predicate<String> p3 = s -> s.length() == 5;

        System.out.println(p1.or(p2).test("mohammad"));
        System.out.println(p1.or(p2).test("ahmad"));
        System.out.println(p1.or(p2).test("husam"));
        System.out.println(p1.and(p3).test("mohammad"));
        System.out.println(p2.and(p3).test("ahmad"));
        System.out.println(p2.and(p3).negate().test("husam"));

    }
}
