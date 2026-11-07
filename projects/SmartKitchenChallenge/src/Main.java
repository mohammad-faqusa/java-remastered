public class Main {

    public static void main(String[] args) {



        SmartKitchen smartKitchen = new SmartKitchen();

        smartKitchen.getDishWasher().setHasWorkToDo(true);
        smartKitchen.getRefrigerator().setHasWorkToDo(true);
        smartKitchen.getCoffeeMaker().setHasWorkToDo(true);


        smartKitchen.getCoffeeMaker().brewCoffee();
        smartKitchen.getDishWasher().doDishes();
        smartKitchen.getRefrigerator().orderFood();


    }
}
