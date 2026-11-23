import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        Double x = getLiteralDoublePrimitive();
        double y = getLiteralDoublePrimitive();



        Integer[] wrapperArray = new Integer[5];
        wrapperArray[0] = 5;
        System.out.println(Arrays.toString(wrapperArray));

        System.out.println(wrapperArray[0].getClass().getName());


        Character[] characterArray = {'a', 'b', 'c' };
        System.out.println(Arrays.toString(characterArray));

        var ourList = getList(1,2,3,4,5,6);
        System.out.println(ourList);

        System.out.println(ourList.getClass().getName());

        var intList = List.of(1,2,3,4,5,6);
        System.out.println(intList);
        System.out.println(intList.get(0).getClass().getName());
        System.out.println(intList.getClass().getName());


    }

    private static ArrayList<Integer> getList(Integer... varargs ) {
        ArrayList<Integer> aList = new ArrayList<>();
        for (Integer i : varargs) {
            aList.add(i);
        }
        return aList;
    }

    private static int returnAnInt(Integer i) {

        return i;
    }

    private static Integer returnAnInteger(int i) {
        return i;
    }


    private static Double getLiteralDoublePrimitive() {

        return 100d;
    }
}
