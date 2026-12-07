import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;

public class Main {

    public static void main(String[] args) {

        Collection<String> list = new HashSet<>();

        String[] names = {"Mohammad", "ahmad", "khaled", "sami", "mahmoud", "saul"};
        list.addAll(Arrays.asList(names));
        System.out.println(list);

        list.add("fred");
        list.addAll(Arrays.asList("Huthaifa", "Eyas", "Ismail"));
        System.out.println(list);
        System.out.println("ahmad is in list ? : " + list.contains("ahmad"));



        list.removeIf(s-> s.charAt(0) == 'M');
        System.out.println(list);

//        list.sort(); // collection interface does not have sort() method




    }
}
