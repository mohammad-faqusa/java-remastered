import java.util.ArrayList;
import java.util.List;

public class Main2 {

    public static void main(String[] args) {

        List<String> list = new ArrayList<>(List.of(
                "alpha", "brabo", "charlie", "delta"
        ));

        for (String s : list) {
            System.out.println(s);
        }

        System.out.println("----------------");
        list.forEach(s -> System.out.println(s));

        String prefix = "nato";

        list.forEach(s -> {
            char first = s.charAt(0);
            System.out.println(prefix + " " + s + " means " + first);
        });

    }
}
