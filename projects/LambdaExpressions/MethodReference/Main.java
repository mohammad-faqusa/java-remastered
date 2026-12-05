import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.*;

public class Main {

    public static void main(String[] args) {

        List<String> list = new ArrayList<>(List.of(
                "Mohammad" , "Saul" , "Amanda", "Sami", "Mahmoud"
        ));
        list.forEach(System.out::println); // this is method reference

        list.forEach(Main::localPrint);

        calculator(Math::addExact, 10 , 25);
        calculator(Integer::sum, 10 , 25);
        calculator(Double::sum, 10.1 , 25.0);


        Supplier<PlainOld> reference1 = PlainOld::new;

        PlainOld newPojo = reference1.get();

        System.out.println("Getting array");
        PlainOld[] pojo1 = seedArray(PlainOld::new, 10);

        calculator(String::concat, "hello", " world");

        Consumer<PlainOld> plain2 = PlainOld::strPojo;

        plain2.accept(new PlainOld());

        BinaryOperator<String> b1 = String::concat;

        BiFunction<String,String, String> b2 = String::concat;
        UnaryOperator<String> u1 = String::toLowerCase;

        System.out.println(u1.apply("HELLO FROM MOHAMMAD"));

        System.out.println(b1.apply("mohammad", "faqusa"));
        System.out.println(b2.apply("Saul", "Waston"));

        String result = "hello".transform(u1);
        System.out.println("result = " + result);

        result = result.transform(String::toLowerCase);
        System.out.println("Result = " + result);

        Function<String, Boolean> f0 = String::isEmpty;
        boolean resultBoolean = result.transform(f0);
        System.out.println(resultBoolean);

        System.out.println(f0.apply(""));

        Consumer<String> plain3 = Main.plainMain()::printPojo;

    }

    private static <T> void calculator(BinaryOperator<T> function, T value1, T value2) {

        T result = function.apply(value1, value2);
        System.out.println("The result of the operation : " + result);
    }
    public static void localPrint(String s) {
        System.out.println(s);
    }

    private static PlainOld[] seedArray(Supplier<PlainOld> reference, int count) {

        PlainOld[] array = new PlainOld[count];
        Arrays.setAll(array,  i -> reference.get());
        return array;
    }

    private static PlainOld plainMain() {
        return new PlainOld();
    }
}

class PlainOld {
    private static int last_id = 1;

    private int id;

    public PlainOld() {
        id = last_id++;
        System.out.println("Creating a PlainOld object");
        System.out.println("The id of Plain Object is : " + id);
    }

    public void strPojo() {
        System.out.println("here is str pojo");
    }

    public void printPojo(String str) {
        System.out.println("here is the printed pojo");
    }
}