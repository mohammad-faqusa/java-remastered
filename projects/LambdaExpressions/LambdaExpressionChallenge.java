import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class LambdaExpressionChallenge {

    public static void main(String[] args) {

        String[] names = {"Mohammad", "Ahmad", "Sami", "Ali", "Suhaib", "Hadi", "Ismael", "ala"};

        Arrays.setAll(names, i -> {
            StringBuilder name = new StringBuilder();
            name.append(names[i]);
            name.append(" " + name.charAt(0) + " ");
            String nameStr = name.toString();
            new ArrayList(List.of(nameStr.split(" ")[0].split(""))).forEach(s -> {
                name.insert(nameStr.length(), s);
                    }

            );
            String lastName = name.toString().split(" ")[name.toString().split(" ").length-1].toLowerCase();
            name.setLength(name.length() - lastName.length());
            name.append(lastName);

            return name.toString();
        });

        System.out.println(Arrays.toString(names));

        ArrayList<String> namesList = new ArrayList<String>(List.of(names));


        namesList.removeIf(s -> s.split(" ")[0].equalsIgnoreCase(s.split(" ")[2]));

        System.out.println(namesList);


    }
}
