import java.util.Arrays;

record Person(String name, String dob, Person[] kids){


    public Person(Person p) {
        this(p.name, p.dob, p.kids == null ? null : Arrays.copyOf(p.kids, p.kids.length));
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", dob='" + dob + '\'' +
                ", kids=" + Arrays.toString(kids) +
                '}';
    }
}


public class Main {

    public static void main(String[] args) {

        Person james = new Person("James", "12/04/2015", null);
        Person sophia = new Person("Sophia", "30/08/2018", null);
        Person ali = new Person("Ali", "09/12/2016", null);
        Person emma = new Person("Emma", "21/02/2020", null);

        Person mohammad = new Person("Mohammad", "15/03/1985",
                new Person[]{james, sophia});

        Person ahmed = new Person("Ahmed", "22/07/1998", null);

        Person sarah = new Person("Sarah", "10/11/1990",
                new Person[]{ali});

        Person adam = new Person("Adam", "05/06/1995", null);

        Person amanda = new Person("Amanda", "18/09/1993",
                new Person[]{emma});

        Person omar = new Person("Omar", "27/01/1999", null);

        Person[] people = {
                mohammad, ahmed, sarah, adam, amanda,
                omar, james, sophia, ali, emma
        };

        Person[] shallowCopy = people.clone();
        Person[] deepCopy = new Person[people.length];

        var mohammadKids = people[0].kids();
        mohammadKids[1] = adam;

//        for (int i = 0; i < people.length; i++) {
//            deepCopy[i] = new Person(people[i]);
//
//        }

        Arrays.setAll(deepCopy, i -> new Person(people[i]));

        System.out.println(Arrays.toString(mohammadKids));
        System.out.println(people[0]);
        for (int i = 0; i < people.length; i++) {
            System.out.printf("%s == %s : %b%n",
                    people[i].name(),
                    deepCopy[i].name(),
                    people[i] == deepCopy[i]);
        }

    }
}

