import java.util.ArrayList;
import java.util.Arrays;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;

public class Main {

    public static void main(String[] args) {


        int result = calculator((a,b) -> a + b , 5 , 8);


        var coords = new ArrayList<>( Arrays.asList(
                new double[]{234.2342, -12423,234},
                new double[]{29, -24,234},
                new double[]{123.4, -454,234},
                new double[]{234.323, -1224,234},
                new double[]{23, 23}
        ));

        coords.forEach(s -> System.out.println(Arrays.toString(s)));

        BiConsumer<Double, Double> p1 = (lat , lng ) -> System.out.printf("lan %.2f , lon %.2f",lat, lng);

        coords.forEach(s -> processPoint(s[0], s[1], p1));
        coords.forEach(s -> processPoint(s[0], s[1], (lat , lng ) -> System.out.printf("lan %.2f , lon %.2f",lat, lng)));


        coords.removeIf(s ->Double.valueOf(s[0]).equals(Double.valueOf(s[1])));
        coords.forEach(s -> processPoint(s[0], s[1], p1));

    }

    public static <T> T calculator(BinaryOperator<T> function, T value1, T value2) {

        T result = function.apply(value1,value2);
        System.out.println("Result of operation : " + result);
        return result;
    }

    public static <T> void processPoint(T t1, T t2, BiConsumer<T, T> consumer) {
        consumer.accept(t1, t2);
    }
}
