public class MainRecord {

    public static void main(String[] args) {

        // Create 3 kids
        PersonRecord kid1 = new PersonRecord("Adam", "2015-03-12");
        PersonRecord kid2 = new PersonRecord("Sara", "2018-07-20");
        PersonRecord kid3 = new PersonRecord("Omar", "2020-01-15");

        // Create the first parent with 2 kids
        PersonRecord person1 = new PersonRecord(
                "Mohammad",
                "1985-05-10",
                new PersonRecord[]{kid1, kid2}
        );

        // Create the second parent with 1 kid
        PersonRecord person2 = new PersonRecord(
                "Ahmad",
                "1990-09-25",
                new PersonRecord[]{kid3}
        );

        System.out.println(person1);
        System.out.println(person2);


        PersonRecord[] kids = person1.kids();

        PersonRecord newKid = new PersonRecord("Yousef", "2017-04-15");

        kids[0] = newKid;

        System.out.println(person1);


        PersonRecord[] returnedKids = person1.kids();

        returnedKids = null;

        System.out.println(returnedKids);
        System.out.println(person1);



    }
}