public class HybridCar extends  Car {
    
    private double avgKmPerLitre; 
    private int batterySize;
    private int cylinders;


    public HybridCar(String discription, double avgKmPerLitre, int batterySize, int cylinders) {
        super(discription);
        this.avgKmPerLitre = avgKmPerLitre;
        this.batterySize = batterySize;
        this.cylinders = cylinders;
    }

    public HybridCar(double avgKmPerLitre, int batterySize, int cylinders) {
        this("Electric Car", avgKmPerLitre, batterySize, cylinders);
    }

    @Override
    protected void runEngine() {
        super.runEngine();
        System.out.println("Running the hybrid engine with avgKmPerLitre: " + avgKmPerLitre);
        System.out.println("Running the hybrid engine with batterySize: " + batterySize);
        System.out.println("Running the hybrid engine with cylinders: " + cylinders);
    }
}
