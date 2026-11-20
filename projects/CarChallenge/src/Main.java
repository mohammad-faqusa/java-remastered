public class Main {

    public static void main(String[] args) {

        Car car = new Car("a general car");
        car.drive();

        Car electricCar = new ElectricCar(10,100);
        electricCar.drive();
        System.out.println("------".repeat(10));

        Car hybrid = new HybridCar(20, 50, 6);
        hybrid.drive();
    }
}
