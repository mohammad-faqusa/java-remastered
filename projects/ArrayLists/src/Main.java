import java.util.Arrays;
import java.util.Comparator;

public class Main {


    public static void main(String[] args) {

        String[] originalArray = new String[]{"first", "second", "third"};
        var originalList = Arrays.asList(originalArray);
//        originalList.add("frouth");
        System.out.println(originalList);

        System.out.println(originalList.getClass().getName());

        System.out.println("list  : " + originalList);
        System.out.println("list  : " + Arrays.toString(originalArray));

        originalList.sort(Comparator.naturalOrder());
        System.out.println("list sorted : " + originalList);

//        originalList.add("fourth");

        String[] stringArray = originalList.toArray(new String[0]);
        System.out.println(Arrays.toString(stringArray));


    }

}
