public class Main {

    public static void main(String[] args) {

        Animal animal = new Animal("Generic animal", "huge", 400);
        doAnimalStuff(animal, "slow");

        Dog dog = new Dog() ;
        doAnimalStuff(dog, "fast");

        Dog yogi = new Dog("yogi" , 15);
        doAnimalStuff(yogi, "fast");

        Dog retriever = new Dog("retriever", 65, "floppy" , "swimmer");
        doAnimalStuff(retriever, "slow");



    }

    public static void doAnimalStuff(Animal animal, String speed) {
        animal.makeNoise();
        animal.move(speed);
        System.out.println(animal);
        System.out.println("____________");
    }
}
