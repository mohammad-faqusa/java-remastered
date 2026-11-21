import java.util.Arrays;

public class Main {

    public static void main(String[] args) {
        int[][] array2 = new int[4][4];
        System.out.println(Arrays.toString(array2));
        System.out.println("array.length = " + array2.length);
        System.out.println("array to string : " + Arrays.toString(array2));

        for(int[] outer : array2) {
            for(int el : outer) {
                System.out.print(el + " ");
            }
            System.out.println("");
        }

        System.out.println();
        System.out.println();
        System.out.println();

        for(var outer : array2) {
            for(var el : outer) {
                System.out.print(el + " ");
            }
            System.out.println("");
        }


    }

}
