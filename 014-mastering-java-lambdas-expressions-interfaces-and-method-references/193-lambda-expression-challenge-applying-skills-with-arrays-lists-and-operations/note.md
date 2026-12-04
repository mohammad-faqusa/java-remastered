## 193 Lambda Expression Challenge: Applying Skills with Arrays, Lists, and Operations

### lambda expression challenge

- this challenge is desinged to exercise our skills using methods on Arrays and ArrayLists ,
- that are targets for lambda expressions

### steps

- create an array of string, populated with firstanames
- use Arrays.setAll, or List.replaceAll , to change the vlaues in this array
- if you need list methods, you need a list backed by the array

- using those two methods, preform the following functions
    - transform names to all uppercase
    - add a randomely generated middle initial and include a period
    - add a last name that is the reverse of the first name
- print your array , using forEach

- create an array list, removing where last name = first name
    - use remove if

### solution

```java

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
            String lastName = name.toString().split(" ")[name.toString().split(" ").length - 1].toLowerCase();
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



```