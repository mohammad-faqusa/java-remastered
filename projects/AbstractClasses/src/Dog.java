public class Dog extends Animal{


    public Dog(String type, String size, double weight) {
        super(type, size, weight);
    }

    @Override
    public void move(String speed) {
        if(speed.equalsIgnoreCase("slow")) {
            System.out.println(getExplicitType() + " walkign");
        } else {
            System.out.println(getExplicitType() + " running");
        }

    }

    @Override
    public void makeNoise() {

        if(type == "wolf") {
            System.out.println("howling");
        } else {
            System.out.println("woof!");
        }

    }
}
