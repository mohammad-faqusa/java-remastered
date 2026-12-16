package dev.lpa;

import external.Child;

public class Main {



    public static void main(String[] args) {

        Parent parent = new Parent("mohammad", "2002", 4);
        Child child = new Child("ali", "2020", 0);

        System.out.println("parent : " + parent );
        System.out.println("child : " + child );

        Generation g = Generation.GEN_Z;

    }
}
