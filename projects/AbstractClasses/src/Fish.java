public class Fish extends Animal{
    public Fish(String type, String size, double weight) {
        super(type, size, weight);
    }

    @Override
    public void move(String speed) {
        if(speed.equalsIgnoreCase("slow")) {
            System.out.println("fish moving wings");
        } else {
            System.out.println("fish moving tails ");
        }
    }

    @Override
    public void makeNoise() {
        System.out.println("bubble sounds");
    }
}
