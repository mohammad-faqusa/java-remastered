public class ElectricCar extends  Car {
    
    private double avgKmPerCharge; 
    private int batterySize;


    public ElectricCar(String discription, double avgKmPerCharge, int batterySize) {
        super(discription);
        this.avgKmPerCharge = avgKmPerCharge;
        this.batterySize = batterySize;
    }

    public ElectricCar(double avgKmPerCharge, int batterySize) {
        this("Electric Car", avgKmPerCharge, batterySize);
    }

    @Override
    protected void runEngine() {
        super.runEngine();
        System.out.println("The electric engine running with battery size : " + batterySize);
    }
}
