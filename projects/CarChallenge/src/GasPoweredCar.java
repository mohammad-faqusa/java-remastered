public class GasPoweredCar extends  Car {

    private double avgKmPerLitre;
    private int cylinders;


    public GasPoweredCar(String discription, double avgKmPerLitre, int cylinders) {
        super(discription);
        this.avgKmPerLitre = avgKmPerLitre;
        this.cylinders = cylinders;
    }

    public GasPoweredCar(double avgKmPerLitre, int cylinders) {
        this("Gas Powered Car", avgKmPerLitre, cylinders);
    }

    @Override
    protected void runEngine() {
        super.runEngine();
        System.out.println("The gas engine running with " + cylinders);
    }
}
