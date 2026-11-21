## 128 Embracing varargs: Flexible Method Parameters and Array Conversions

```java

public class Main {

    public static void main(String... args) {

        System.out.println("hello world again");
        String[] splitStrings = "Hello world again".split(" ");
        printText(splitStrings);

        System.out.println("-".repeat(30));
        printText("hello");
        printText("hello", "world");

        String[] sArray = {"first", "second", "third", "fourth", "fifth"};
        System.out.println(String.join(",", "hello", "world", "thank you"));
        System.out.println(String.join(",", sArray));

    }

    private static void printText(String... textList) {
        for(String t : textList) {
            System.out.println(t);
        }
    }
}

```