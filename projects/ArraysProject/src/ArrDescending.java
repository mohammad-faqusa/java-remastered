import java.util.Scanner;

public class ArrDescending {


    private static Scanner sc = new Scanner(System.in);

    public static int[] getIntegers(int size) {
        int[] arr = new int[size];

        for (int i = 0; i < size; i++) {
            System.out.println("enter the number ");
            arr[i] = sc.nextInt();
        }
        return arr;
    }

    public static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.println("Element " + i + " contents " + arr[i]);
        }
    }

    public static int[] sortIntegers(int[] arr) {


        boolean flag = true;
        int temp;

        while(flag) {
            flag = false;

            for (int i = 0; i < arr.length - 1; i++) {
                if(arr[i] < arr[i + 1]) {
                    temp = arr[i];
                    arr[i] = arr[i+1];
                    arr[i+1] = temp;
                    flag = true;
                }
            }
        }
        return arr;
    }
}
