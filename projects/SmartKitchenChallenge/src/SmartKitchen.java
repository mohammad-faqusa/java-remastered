public class SmartKitchen {

    private CoffeeMaker coffeeMaker = new CoffeeMaker();
    private DishWasher dishWasher = new DishWasher();
    private Refrigerator refrigerator = new Refrigerator();


    public void addWater() {
        coffeeMaker.setHasWorkToDo(true);
    }

    public void pourMilk() {
        refrigerator.setHasWorkToDo(true);
    }

    public void loadDishWasher() {
        dishWasher.setHasWorkToDo(true);
    }

    public void setKichenState(boolean coffeStatus, boolean refStatus, boolean washerStatus) {
        coffeeMaker.setHasWorkToDo(coffeStatus);
        refrigerator.setHasWorkToDo(refStatus);
        dishWasher.setHasWorkToDo(washerStatus);
    }

    public void doKitchenWork() {

        coffeeMaker.brewCoffee();
        refrigerator.orderFood();
        dishWasher.doDishes();
    }

    public CoffeeMaker getCoffeeMaker() {
        return coffeeMaker;
    }

    public DishWasher getDishWasher() {
        return dishWasher;
    }

    public Refrigerator getRefrigerator() {
        return refrigerator;
    }
}
