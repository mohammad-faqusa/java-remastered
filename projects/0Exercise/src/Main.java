public class Main {


    public static void main(String[] args) {
        Customer customer1 = new Customer();

        Customer mohammad = new Customer("mohammad" , 1000 , "m@f.com");


        House blueHouse = new House("blue");
        House anotherHouse = blueHouse;

        System.out.println(blueHouse.getColor());
        System.out.println(anotherHouse.getColor());

        anotherHouse.setColor("red");
        System.out.println(blueHouse.getColor());
        System.out.println(anotherHouse.getColor());

        House greenHouse = new House("green");
        anotherHouse = greenHouse;

        System.out.println(blueHouse.getColor());
        System.out.println(anotherHouse.getColor());
        System.out.println(greenHouse.getColor());


        Dog rex = new Dog("rex");
        Dog flutty = new Dog("flutty");

        rex.printName();
        flutty.printName();


        Calculator.printSum(55, 100);

        rex.bark();

    }
}
