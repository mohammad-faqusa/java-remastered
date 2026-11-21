import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {


        int[] firstArray = getRandomArray(10);
        System.out.println(Arrays.toString(firstArray));
        Arrays.sort(firstArray);
        System.out.println(Arrays.toString(firstArray));

        int[] secondArray = new int[10];
        System.out.println(Arrays.toString(secondArray));
        Arrays.fill(secondArray, 5);
        System.out.println(Arrays.toString(secondArray));

        int[] thirdArray = getRandomArray(10);
        System.out.println(Arrays.toString(thirdArray));

        int[] fourthArray = Arrays.copyOf(thirdArray, thirdArray.length);
        System.out.println(Arrays.toString(fourthArray));

        Arrays.sort(fourthArray);
        System.out.println(Arrays.toString(thirdArray));
        System.out.println(Arrays.toString(fourthArray));

        int[] smallArray = Arrays.copyOf(thirdArray, 5);
        System.out.println(Arrays.toString(smallArray));

        int[] largerArray = Arrays.copyOf(thirdArray, 15);
        System.out.println(Arrays.toString(largerArray));

        String[] sArray = {"Mohammad", "Ahmad", "Sami" , "Ali", "Ehsan"};
        Arrays.sort(sArray);
        System.out.println(Arrays.toString(sArray));
        System.out.println(Arrays.binarySearch(sArray, "Mohammad"));


        int[] s1 = {1,2,3,4,5,6};
        int[] s2 = {1,2,3,4,5,6};

        if(Arrays.equals(s1, s2)) {
            System.out.println("the both arrays are equal");
        } else {
            System.out.println("they are not equal ");
        }

        int[] descArray = getRandomArray(10);
        int[] sortedDescArray = sortIntegers(descArray);
        System.out.println(Arrays.toString(descArray));
        System.out.println(Arrays.toString(sortedDescArray));


    }

    private static int[] sortIntegers(int[] arr) {

        System.out.println("the length is : " + arr.length);
        int[] sortedArr = Arrays.copyOf(arr, arr.length);

        boolean flag = true;
        int temp;

        while(flag) {
            flag = false;

            for (int i = 0; i < sortedArr.length - 1; i++) {

                if(sortedArr[i] < sortedArr[i+1]) {
                    temp = sortedArr[i];
                    sortedArr[i] = sortedArr[i+1];
                    sortedArr[i+1] = temp;
                    flag = true;
                }
            }
        }
        return sortedArr;
    }

    public static int[] getRandomArray(int len) {
        Random random = new Random();
        int[] newInt = new int[len];

        for (int i = 0; i < len; i++) {
            newInt[i] = random.nextInt(100);
        }

        return newInt;
    }
}
