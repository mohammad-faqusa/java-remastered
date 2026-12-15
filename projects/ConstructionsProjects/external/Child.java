package external;

import dev.lpa.Parent;

import java.util.Random;

public class Child extends Parent {

    private final int year;



    {
        System.out.println("this is before child constructor ");
//        year = 2001;
    }

    public Child(String name, String dob, int siblings) {
        super(name, dob, siblings);
        this.year = 2002;
        System.out.println("this is child constructor ");

    }

    {
        System.out.println("this is after child constructor ");
        System.out.println("the birth order is " + getBirthOrder());
    }


    private final String getBirthOrder() {
        if(siblings == 0) {
            return "only one";
        }
        return String.valueOf(new Random().nextInt(1, siblings + 2));
    }

}
