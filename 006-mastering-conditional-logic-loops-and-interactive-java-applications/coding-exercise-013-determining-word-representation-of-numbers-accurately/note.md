```markdown
## Coding Challenge: Determining Word Representation Of Numbers Accurately

### Objective

Write a method called `printNumberInWord`. The method has one parameter `number` which is a whole number (`int`). The
method needs to print `"ZERO"`, `"ONE"`, `"TWO"`, ... `"NINE"`, `"OTHER"` if the `int` parameter `number` is 0, 1,
2, .... 9 or other for any other number including negative numbers.

* **Constraints:** Must be `public static`. Do not add a `main` method to the solution code.

---

### Solution 1: Traditional Switch Statement

This is the standard approach using traditional case labels and `break` statements.

```java
public class NumberInWord {

    public static void printNumberInWord(int number) {
        switch (number) {
            case 0:
                System.out.println("ZERO");
                break;
            case 1:
                System.out.println("ONE");
                break;
            case 2:
                System.out.println("TWO");
                break;
            case 3:
                System.out.println("THREE");
                break;
            case 4:
                System.out.println("FOUR");
                break;
            case 5:
                System.out.println("FIVE");
                break;
            case 6:
                System.out.println("SIX");
                break;
            case 7:
                System.out.println("SEVEN");
                break;
            case 8:
                System.out.println("EIGHT");
                break;
            case 9:
                System.out.println("NINE");
                break;
            default:
                System.out.println("OTHER");
        }
    }
}

```

---

### Solution 2: Enhanced Switch Expression (Java 14+)

This is the modern, concise approach. The switch acts as an expression that returns a value directly into the
`System.out.println()` method, satisfying the `void` return type requirement without repeating the print statement.

```java
public class NumberInWord {

    public static void printNumberInWord(int number) {
        System.out.println(switch (number) {
            case 0 -> "ZERO";
            case 1 -> "ONE";
            case 2 -> "TWO";
            case 3 -> "THREE";
            case 4 -> "FOUR";
            case 5 -> "FIVE";
            case 6 -> "SIX";
            case 7 -> "SEVEN";
            case 8 -> "EIGHT";
            case 9 -> "NINE";
            default -> "OTHER";
        });
    }

    // Alternative: If the method needs to return a String instead of printing
    public static String numberToWord(int number) {
        return switch (number) {
            case 0 -> "ZERO";
            case 1 -> "ONE";
            // ... (cases 2-8)
            case 9 -> "NINE";
            default -> "OTHER";
        }; // Semicolon required here
    }
}

```

```

<ElicitationsGroup message="Whenever you have this copied to your notes, choose your next step:">
  <Elicitation label="Drop the next batch of notes" query="Here are my notes for the next section of the Java Masterclass."/>
  <Elicitation label="Give me a loops challenge" query="Give me a `for` loop challenge related to processing arrays of sensor data."/>
</ElicitationsGroup>

```