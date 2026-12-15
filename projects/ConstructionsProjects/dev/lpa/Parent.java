package dev.lpa;

public class Parent {

    private final String name;
    private final String dob;
    protected final int siblings;

    static {
        System.out.println("this is static intializer 0 ");
    }

    {
        System.out.println("this is block 1 before constructor ()");
//        name = "mohammad";
//        dob = "2002";
    }

    static {
        System.out.println("this is static intializer 1 ");
    }

//    public Parent() {
//        System.out.println("this is the constructor () ");
//    }

    public Parent(String name, String dob, int siblings) {
        System.out.println("in the parent constructor (name, dob, siblings ");
        this.name = name;
        this.dob = dob;
        this.siblings = siblings;
    }

    {
        System.out.println("this is the block 2 after constructor () ");
    }


    public String getName() {
        return name;
    }

    public String getDob() {
        return dob;
    }



    @Override
    public String toString() {
        return "Parent{" +
                "name='" + name + '\'' +
                ", dob='" + dob + '\'' +
                '}';
    }
}
