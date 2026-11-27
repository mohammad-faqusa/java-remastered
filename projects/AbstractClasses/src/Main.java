import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

//        Animal animal = new Animal("dog", "large", 44) {
//            @Override
//            public void move(String speed) {
//                System.out.println("moving");
//            }
//
//            @Override
//            public void makeNoise() {
//                System.out.println("make noise");
//            }
//        };
//
//        animal.makeNoise();

        Dog dog = new Dog("wolf" , "big" , 100);
        dog.makeNoise();

        doAnimalStuff(dog);

        Animal wolf = new Dog("wolf", "big", 100);
        doAnimalStuff(wolf);

        ArrayList<Animal>animals = new ArrayList<>();
        animals.add(dog);
        animals.add(wolf);
        animals.add(new Fish("gold fish", "mid", 20));
        animals.add(new Horse("black horse", "large" , 300));


        for (Animal animal : animals) {
            doAnimalStuff(animal);
            if(animal instanceof Mamal currentMamal) {
                currentMamal.shedHair();
            }
            System.out.println("-".repeat(30));
        }

    }

    private static void doAnimalStuff(Animal animal) {
        animal.makeNoise();
        animal.move("slow");
    }
}
