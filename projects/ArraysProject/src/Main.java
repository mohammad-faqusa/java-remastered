public class Main {

    public static void main(String[] args) {

        int[] myIntArray = new int[10];
        myIntArray[5] = 50;

        double[] myDoubleArray = new double[10];
        myDoubleArray[2] = 3.5;

        System.out.println(myDoubleArray[2]);

        int[] firstFivePositives = new int[]{1,2,3,4,5,6};

        int[] numbers = {1,2,3,4,5,6};

        System.out.println(firstFivePositives[4]);
        System.out.println(numbers[2]);
        System.out.println(numbers.length);

        int[] newArray;
        newArray = new int[]{1,2,34,5,3,3};

        for (int i = 0; i < newArray.length; i++) {
            System.out.print(newArray[i] + " " );
        }

        int[] newarr = new int[10];

        for (int i = 0; i < newarr.length; i++) {
            System.out.printf("%d ",newarr[i]);

        }
        System.out.println();


    }
}
