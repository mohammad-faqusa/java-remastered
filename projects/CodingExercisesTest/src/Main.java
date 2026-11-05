public class Main {

    public static void main(String[] args) {

        printSquareStar(8);
    }
    public static void printSquareStar(int number) {

        if(number < 5) {
            System.out.println("Invalid Value");
            return;
        }

        for(int i = 1 ; i <= number ; i++) {

            if(i == 1 || i == number) {
                for (int j = 1 ; j <= number ; j++ ) {
                    System.out.print("*");
                }
                System.out.println("");
                continue;
            }

            for(int j = 1; j <= number ; j++ ) {


                if(j == 1 || j == number){
                    System.out.print("*");
                    continue;
                }
                if(j == i || j == number - i + 1) {
                    System.out.print("*");
                    continue;
                }

                System.out.print(" ");


            }
            System.out.println("");
        }

    }
}

// i = 2 , j = 4
