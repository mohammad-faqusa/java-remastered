## 074 Handling Exceptions And Introducing The Scanner Class

### when using system.concole in ide

- raise error

### what is exception

#### cathcing an excpeiton

- try catch

```jshelllanguage

    try {
        // statements that might get errors 

    } catch (Exception e) {

    }
```

### Scanner class

- use new keyword to instantiate

```jshelllanguage

    Scanner sc = new Scanner(System.in);


```

- for a file

```jshelllanguage

    Scanner sc = new Scanner(new File("nameOfFileOnFileSystem"));


```

#### the library

```jshelllanguage

import java.util.Scanner;
```

### add auto-import setting

- intellij settings
    - editor
        - general
            - auto import
                - enable the two options :
                    - add unambiguous
                    - optimize

```java

public class Main {

    public static void main(String[] args) {

        int currentYear = 2026;

        try {
            System.out.println(getInputFromConsole(currentYear));
            System.out.println(getInputFromScanner(currentYear));
        } catch (NullPointerException e) {


        }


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

        Scanner sc = new Scanner(System.in);

        System.out.println("Hi, What is your name? ");
        String name = sc.nextLine();
        System.out.println("Hi " + name + ", nice to meet you ");

        System.out.println("what is your date of birth");
        String userDateOfBirth = sc.nextLine();

        int age = currentYear - Integer.parseInt(userDateOfBirth);

        System.out.println("you are " + age + " old");

        return "";
    }
}
```