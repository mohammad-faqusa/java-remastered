public class Main {

    public static void main(String[] args) {

        // Create 3 kids
        Person kid1 = new Person();
        kid1.setName("Adam");
        kid1.setDob("2015-03-12");

        Person kid2 = new Person();
        kid2.setName("Sara");
        kid2.setDob("2018-07-20");

        Person kid3 = new Person();
        kid3.setName("Omar");
        kid3.setDob("2020-01-15");

        // Create the first parent with 2 kids
        Person person1 = new Person();
        person1.setName("Mohammad");
        person1.setDob("1985-05-10");
        person1.setKids(new Person[]{kid1, kid2});

        // Create the second parent with 1 kid
        Person person2 = new Person();
        person2.setName("Ahmad");
        person2.setDob("1990-09-25");
        person2.setKids(new Person[]{kid3});

        System.out.println(person1);
        System.out.println(person2);

        Person[] kids = person1.getKids();

        Person newKid = new Person();
        newKid.setName("Yousef");
        newKid.setDob("2017-04-15");

        kids[0] = newKid;

        System.out.println(person1);






    }
}