import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.BinaryOperator;
import java.util.function.Supplier;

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
}

class PlainOld {
    private static int last_id = 1;

    private int id;

    public PlainOld() {
        id = last_id++;
        System.out.println("Creating a PlainOld object");
        System.out.println("The id of Plain Object is : " + id);
    }
}