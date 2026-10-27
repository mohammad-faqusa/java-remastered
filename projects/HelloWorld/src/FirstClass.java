public class FirstClass {
    public static void main(String[] args) {
        System.out.println("Hello Tim");

        boolean isAlian = false;

        if (isAlian == false) { //
            System.out.println("It is not alien!");
        }

        int topScore = 80;
        if (topScore > 100) {
            System.out.println("you got high score ");
        }

        if (topScore < 100) {
            System.out.println("you got lower than 100 ");
        }

        if (topScore <= 100) {
            System.out.println("you got lower than 100 ");
        }

        int secondTopScore = 60;
        if (topScore > secondTopScore && topScore < 100) {
            System.out.println("greater than second top score and less than 100");
        }

        int newValue = 50;

        if (newValue == 50) {
            System.out.println("This is an error");
        }

        boolean isCar = false;

        if (isCar = true) {
            System.out.println("This is not supposed to happen ");
        }

        if (!isCar) {
            System.out.println("It is not a car");
        }

        String makeOfCar = "Volkswegan";
        boolean isDomestic = makeOfCar == "Volkswagen" ? true : false;

        if (isDomestic) {
            System.out.println("it is domestic");
        } else {
            System.out.println("it is not domestic");
        }

        int ageOfClient = 20;

        String ageText = ageOfClient >= 18 ? "greater than 18" : "less than 18" ;

    }
}