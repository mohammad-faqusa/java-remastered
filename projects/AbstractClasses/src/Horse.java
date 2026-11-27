public class Horse extends Mamal{


    public Horse(String type, String size, double weight) {
        super(type, size, weight);
    }

    @Override
    public void shedHair() {
        System.out.println(getExplicitType() + " shed hair in spring");
    }

    @Override
    public void move(String speed) {

        System.out.print(getExplicitType() + " " );
        System.out.println(speed.equals("slow") ? "walk" : "run");

    }

    @Override
    public void makeNoise() {

    }
}
