## 073 Parsing Values And Reading Console Input – system.console () Overview

- we will use both of features (static and instance) methods
- we will create an applicaiton
    - enter name and year of birth
    - then calculate the age of the user

- when we read data in from either a file of from user input, it is commonly in String

### summary of operators

- addition is used for nymeric types and char as other operators, but it is the only used with string

### steps

- create new project `ReadingUserInput`

```java

public class Main {

    static void main() {
        String currentYear = "2026";
        String userDateOfBirth = "2002";

        System.out.println("Age = " + (currentYear - userDateOfBirth)); // we have a problem 
    }
}
```

### wrapper method

- Integer
    - method : parseInt
- Double
    - method : parseDouble

```jshelllanguage

    int currentYear = 2026;
    String userDateOfBirth = "2002";

    int dateOfBirth=Integer.parseInt(userDateOfBirth)
    System.out.println("Age = "+(currentYear-dateOfBirth)); // we have a problem 

    String userAgeWithPartialYear="24.5";

    double ageWithPartialYear=Double.parseDouble(userAgeWithPartialYear)
```

## reading data from the console

| technicue              | description                                                                                                                                      |
|------------------------|--------------------------------------------------------------------------------------------------------------------------------------------------|
| System.in              | it is not easy to use for beginners , and lots of code has been built around it , to make it easier                                              |
| System.console         | easier support for reading a single line and prompting user for infromation. Although this is easy to use, but it doean't work in IDE's          |
| command line arguments | commonly used, but does not allow us to create an interactive application                                                                        |
| Scanner                | was built to be a common way for read input, either using System.in. for beginners, it is much esier to understand than the bare bones System.in |

### writing code

```java

public class Main {

    static void main() {

        int currentYear = 2026;

        System.out.println(getInputFromConsole(currentYear));
        System.out.println(getInputFromConsole(currentYear));


    }

    public static String getInputFromConsole(int currentYear) {

        String name = System.console().readLine("Hi, what is your name? ");
        System.out.println("Hi " + name + ", nice to meet you ");

        return "";
    }

    public static String getInputFromScanner(int currentYear) {

        return "";
    }
}
```

```java


public class Main {

    public static void main(String[] args) {

        int currentYear = 2026;

        System.out.println(getInputFromConsole(currentYear));
        System.out.println(getInputFromScanner(currentYear));


    }


    public static String getInputFromConsole(int currentYear) {

        String name = System.console().readLine("Hi, what is your name? ");
        System.out.println("Hi " + name + ", nice to meet you ");

        String userDateOfBirth = System.console().readLine("What is your date of birth? ");

        int age = currentYear - Integer.parseInt(userDateOfBirth);

        System.out.println("you are " + age + " old");
        return "";
    }

    public static String getInputFromScanner(int currentYear) {

        return "";
    }
}

```