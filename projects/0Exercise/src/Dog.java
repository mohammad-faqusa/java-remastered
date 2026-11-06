public class Dog {

    private String name ;

    public Dog(String name) {
        this.name = name;
    }

    public void bark() {
        System.out.println("woof");
    }

    public void printName() {
        System.out.println("the dog name is " + name);
    }


}
